package com.decodex.br.config.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

import com.decodex.br.config.multitenancy.TenantContext;
import java.util.UUID;

@Service
public class TokenService {
    private static final String TENANT_ID_CLAIM = "tenant_id";

    private static final String ISSUER = "gestao-financeira-api";


    @Value("${api.security.token.secret}")
    private String secret;

    public record TokenPayload(String username, UUID tenantId) {}

    @PostConstruct
    void validateSecret() {
        if (secret == null || secret.isBlank()) {
            throw new IllegalStateException(
                    "A variável JWT_SECRET precisa estar configurada para iniciar a aplicação.");
        }
    }

    public String generateToken(UserDetails userDetails, UUID tenantId) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            UUID tenant = tenantId != null ? tenantId : TenantContext.getTenantId();
            if (tenant == null) {
                tenant = TenantContext.DEFAULT_TENANT_ID;
            }
            return JWT.create()
                    .withIssuer(ISSUER)
                    .withSubject(userDetails.getUsername())
                    .withClaim(TENANT_ID_CLAIM, tenant.toString())
                    .withExpiresAt(genExpirationDate())
                    .sign(algorithm);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar token JWT", exception);
        }
    }

    public String generateToken(UserDetails userDetails) {
        return generateToken(userDetails, TenantContext.getTenantId());
    }

    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (JWTVerificationException _) {
            return null;
        }
    }

    public TokenPayload validateAndExtract(String token) {
        if (token == null || token.isBlank()) {
            return null;
        }
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            DecodedJWT decoded = JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token);

            String username = decoded.getSubject();
            String tenantStr = decoded.getClaim(TENANT_ID_CLAIM).asString();
            UUID tenantId = tenantStr != null ? UUID.fromString(tenantStr) : TenantContext.DEFAULT_TENANT_ID;

            return new TokenPayload(username, tenantId);
        } catch (Exception _) {
            return null;
        }
    }

    public UUID extractTenantId(String token) {
        if (token == null || token.isBlank()) {
            return TenantContext.DEFAULT_TENANT_ID;
        }
        try {
            DecodedJWT decoded = JWT.decode(token);
            String tenantStr = decoded.getClaim(TENANT_ID_CLAIM).asString();
            return tenantStr != null ? UUID.fromString(tenantStr) : TenantContext.DEFAULT_TENANT_ID;
        } catch (Exception _) {
            return TenantContext.DEFAULT_TENANT_ID;
        }
    }

    private Instant genExpirationDate() {
        return Instant.now().plus(15, ChronoUnit.MINUTES);
    }
}

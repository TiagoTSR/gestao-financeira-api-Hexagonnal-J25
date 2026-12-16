package com.decodex.br.domain.model;

import java.util.UUID;

import com.decodex.br.domain.annotation.Default;
import static com.decodex.br.domain.validations.UsuarioValidation.validarEmail;
import static com.decodex.br.domain.validations.UsuarioValidation.validarUsername;

public class Usuario {

    private static final UUID TENANT_PADRAO = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final UUID id;
    private final String username;
    private Senha password;
    private String email;
    private final UUID tenantId;

    public Usuario(UUID id, String username, String password, String email, UUID tenantId) {
        this.id = id;
        this.username = validarUsername(username);
        this.password = new Senha(password);
        this.email = validarEmail(email);
        this.tenantId = tenantId != null ? tenantId : TENANT_PADRAO;
    }

    @Default
    public Usuario(UUID id, String username, String password, String email) {
        this(id, username, password, email, TENANT_PADRAO);
    }

    public Usuario(String username, String password, String email) {
        this(null, username, password, email, TENANT_PADRAO);
    }

    public void alterarSenha(String novoHash) {
        this.password = new Senha(novoHash);
    }

    public void alterarEmail(String novoEmail) {
        this.email = validarEmail(novoEmail);
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password.getHash();
    }

    public String getEmail() {
        return email;
    }

    public UUID getTenantId() {
        return tenantId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return id != null && id.equals(usuario.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}

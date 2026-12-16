package com.decodex.br.application.dto.pessoa;

import com.decodex.br.domain.model.Endereco;
import com.decodex.br.domain.model.Pessoa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PessoaUpdateDTO(
    @NotBlank String nome,
    String logradouro,
    String numero,
    String complemento,
    String bairro,
    String cep,
    String cidade,
    String estado,
    @NotNull Boolean ativo,
    EnderecoInputDTO endereco
) {
    public record EnderecoInputDTO(
        String logradouro,
        String numero,
        String complemento,
        String bairro,
        String cep,
        String cidade,
        String estado
    ) {}

    public PessoaUpdateDTO(
        String nome,
        String logradouro,
        String numero,
        String complemento,
        String bairro,
        String cep,
        String cidade,
        String estado,
        Boolean ativo
    ) {
        this(nome, logradouro, numero, complemento, bairro, cep, cidade, estado, ativo, null);
    }

    public Pessoa toDomain() {
        String log = logradouro;
        String num = numero;
        String comp = complemento;
        String bai = bairro;
        String c = cep;
        String cid = cidade;
        String est = estado;
        if (endereco != null) {
            log = preferir(endereco.logradouro(), log);
            num = preferir(endereco.numero(), num);
            comp = preferir(endereco.complemento(), comp);
            bai = preferir(endereco.bairro(), bai);
            c = preferir(endereco.cep(), c);
            cid = preferir(endereco.cidade(), cid);
            est = preferir(endereco.estado(), est);
        }

        Endereco end = null;
        if (log != null || c != null || cid != null || est != null || bai != null) {
            end = new Endereco(log, num, comp, bai, c, cid, est);
        }

        return new Pessoa(null, nome, end, ativo);
    }
    private static String preferir(String aninhado, String original) {
        return aninhado != null ? aninhado : original;
    }
}

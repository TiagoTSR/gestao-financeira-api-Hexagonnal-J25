package com.decodex.br.domain.model;

import java.util.UUID;

import com.decodex.br.domain.annotation.Default;
import static com.decodex.br.domain.validations.PessoaValidation.validarAtivo;
import static com.decodex.br.domain.validations.PessoaValidation.validarEndereco;
import static com.decodex.br.domain.validations.PessoaValidation.validarId;
import static com.decodex.br.domain.validations.PessoaValidation.validarNome;

public class Pessoa {

	private final UUID id;

	private String nome;

	private Endereco endereco;

	private Boolean ativo;

	@Default
	public Pessoa(UUID id, String nome, Endereco endereco, Boolean ativo) {
		this.id = id;
		this.nome = validarNome(nome, "Nome");
		this.endereco = validarEndereco(endereco);
		this.ativo = validarAtivo(ativo);
	}

	public Pessoa(String nome, Endereco endereco, Boolean ativo) {
		this(null, nome, endereco, ativo);
	}

	public Pessoa(UUID id, String nome) {
		this.id = validarId(id);
		this.nome = validarNome(nome, "Nome");
		this.endereco = null;
		this.ativo = null;
	}

	public void alterarNome(String novoNome) {
		this.nome = validarNome(novoNome, "Nome");
	}

	public void alterarEndereco(Endereco novoEndereco) {
		this.endereco = validarEndereco(novoEndereco);
	}

	public void alterarAtivo(Boolean alteracaoAtivo) {
		this.ativo = validarAtivo(alteracaoAtivo);
	}

	public void ativar() {
		this.ativo = true;
	}

	public void desativar() {
		this.ativo = false;
	}

	public void atualizar(String novoNome, Endereco novoEndereco, Boolean novoAtivo) {
		String nomeValidado = validarNome(novoNome, "Nome");
		Endereco enderecoValidado = validarEndereco(novoEndereco);
		Boolean ativoValidado = validarAtivo(novoAtivo);

		this.nome = nomeValidado;
		this.endereco = enderecoValidado;
		this.ativo = ativoValidado;
	}

	public void atualizarCampos(Pessoa novosDados) {
		if (novosDados != null) {
			atualizar(novosDados.nome, novosDados.endereco, novosDados.ativo);
		}
	}

	public UUID getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public Endereco getEndereco() {
		return endereco;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public boolean isAtivo() {
		return Boolean.TRUE.equals(this.ativo);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;

		Pessoa pessoa = (Pessoa) o;

		return id != null && id.equals(pessoa.id);
	}

	@Override
	public int hashCode() {
		return getClass().hashCode();
	}
}
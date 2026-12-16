package com.decodex.br.domain.model;

import static com.decodex.br.domain.validations.LancamentoValidation.validarCategoria;
import static com.decodex.br.domain.validations.LancamentoValidation.validarDataVencimento;
import static com.decodex.br.domain.validations.LancamentoValidation.validarDescricao;
import static com.decodex.br.domain.validations.LancamentoValidation.validarPessoa;
import static com.decodex.br.domain.validations.LancamentoValidation.validarStatus;
import static com.decodex.br.domain.validations.LancamentoValidation.validarTipo;
import static com.decodex.br.domain.validations.LancamentoValidation.validarValor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import com.decodex.br.domain.annotation.Default;

public class Lancamento {

    private final UUID id;

    private String descricao;

    private LocalDate dataVencimento;

    private LocalDate dataPagamento;

    private BigDecimal valor;

    private String observacao;

    private TipoLancamento tipo;

    private Categoria categoria;

    private Pessoa pessoa;

    private StatusLancamento status;

    private BigDecimal valorPago;

    private Integer numeroParcela;

    private Integer totalParcelas;

    public record DadosBasicos(UUID id, String descricao, LocalDate dataVencimento, LocalDate dataPagamento,
                               BigDecimal valor, String observacao, TipoLancamento tipo,
                               Categoria categoria, Pessoa pessoa) {}

    public record Detalhes(StatusLancamento status, BigDecimal valorPago,
                           Integer numeroParcela, Integer totalParcelas) {}

    @Default
    public Lancamento(DadosBasicos dados, Detalhes detalhes) {
        this.id = dados.id();
        this.descricao = validarDescricao(dados.descricao());
        this.dataVencimento = validarDataVencimento(dados.dataVencimento());
        this.dataPagamento = dados.dataPagamento();
        this.valor = validarValor(dados.valor());
        this.observacao = dados.observacao();
        this.tipo = validarTipo(dados.tipo());
        this.categoria = validarCategoria(dados.categoria());
        this.pessoa = validarPessoa(dados.pessoa());
        StatusLancamento statusPadrao = dataPagamento != null ? this.tipo.getStatusQuitado() : StatusLancamento.PENDENTE;
        StatusLancamento statusInicial = detalhes != null && detalhes.status() != null ? detalhes.status() : statusPadrao;
        this.status = validarStatus(statusInicial, this.tipo);
        this.valorPago = detalhes != null ? detalhes.valorPago() : valorPagoPadrao();
        this.numeroParcela = detalhes != null && detalhes.numeroParcela() != null ? detalhes.numeroParcela() : 1;
        this.totalParcelas = detalhes != null && detalhes.totalParcelas() != null ? detalhes.totalParcelas() : 1;
    }

    private BigDecimal valorPagoPadrao() {
        return dataPagamento != null ? valor : null;
    }

    public void alterarDescricao(String novaDescricao) {
        this.descricao = validarDescricao(novaDescricao);
    }

    public void alterarDataVencimento(LocalDate novaDataVencimento) {
        this.dataVencimento = validarDataVencimento(novaDataVencimento);
    }

    public void alterarDataPagamento(LocalDate novaDataPagamento) {
        this.dataPagamento = novaDataPagamento;
        if (novaDataPagamento != null && this.status.isPendente()) {
            this.status = this.tipo.getStatusQuitado();
            if (this.valorPago == null) {
                this.valorPago = this.valor;
            }
        } else if (novaDataPagamento == null && this.status.isQuitado()) {
            this.status = StatusLancamento.PENDENTE;
            this.valorPago = null;
        }
    }

    public void alterarValor(BigDecimal novoValor) {
        this.valor = validarValor(novoValor);
    }

    public void alterarObservacao(String novaObservacao) {
        this.observacao = novaObservacao;
    }

    public void alterarTipo(TipoLancamento novoTipo) {
        this.tipo = validarTipo(novoTipo);
        if (this.status != null && this.status.isQuitado()) {
            this.status = this.tipo.getStatusQuitado();
        }
    }

    public void alterarCategoria(Categoria novaCategoria) {
        this.categoria = validarCategoria(novaCategoria);
    }

    public void alterarPessoa(Pessoa novaPessoa) {
        this.pessoa = validarPessoa(novaPessoa);
    }

    public void quitar(LocalDate dataPagamento, BigDecimal valorPago) {
        this.dataPagamento = dataPagamento != null ? dataPagamento : LocalDate.now(java.time.ZoneId.systemDefault());
        this.valorPago = valorPago != null ? validarValor(valorPago) : this.valor;
        this.status = this.tipo.getStatusQuitado();
    }

    public void cancelar() {
        this.status = StatusLancamento.CANCELADO;
    }

    public void reabrir() {
        this.status = StatusLancamento.PENDENTE;
        this.dataPagamento = null;
        this.valorPago = null;
    }

    public void alterarStatus(StatusLancamento novoStatus) {
        this.status = validarStatus(novoStatus != null ? novoStatus : StatusLancamento.PENDENTE, this.tipo);
    }

    public void alterarValorPago(BigDecimal novoValorPago) {
        this.valorPago = novoValorPago;
    }

    public void alterarNumeroParcela(Integer novoNumeroParcela) {
        this.numeroParcela = novoNumeroParcela != null ? novoNumeroParcela : 1;
    }

    public void alterarTotalParcelas(Integer novoTotalParcelas) {
        this.totalParcelas = novoTotalParcelas != null ? novoTotalParcelas : 1;
    }

    public record Atualizacao(String descricao, LocalDate dataVencimento, LocalDate dataPagamento,
                              BigDecimal valor, String observacao, TipoLancamento tipo,
                              Categoria categoria, Pessoa pessoa) {}

    public void atualizar(Atualizacao dados) {
        String novaDescricao = dados.descricao();
        LocalDate novaDataVencimento = dados.dataVencimento();
        LocalDate novaDataPagamento = dados.dataPagamento();
        BigDecimal novoValor = dados.valor();
        String novaObservacao = dados.observacao();
        TipoLancamento novoTipo = dados.tipo();
        Categoria novaCategoria = dados.categoria();
        Pessoa novaPessoa = dados.pessoa();
        String descricaoValidada = validarDescricao(novaDescricao);
        LocalDate vencimentoValidado = validarDataVencimento(novaDataVencimento);
        BigDecimal valorValidado = validarValor(novoValor);
        TipoLancamento tipoValidado = validarTipo(novoTipo);
        Categoria categoriaValidada = validarCategoria(novaCategoria);
        Pessoa pessoaValidada = validarPessoa(novaPessoa);

        this.descricao = descricaoValidada;
        this.dataVencimento = vencimentoValidado;
        this.dataPagamento = novaDataPagamento;
        this.valor = valorValidado;
        this.observacao = novaObservacao;
        this.tipo = tipoValidado;
        this.categoria = categoriaValidada;
        this.pessoa = pessoaValidada;

        if (novaDataPagamento != null && this.status.isPendente()) {
            this.status = tipoValidado.getStatusQuitado();
            if (this.valorPago == null) {
                this.valorPago = valorValidado;
            }
        } else if (novaDataPagamento == null && this.status.isQuitado()) {
            this.status = StatusLancamento.PENDENTE;
            this.valorPago = null;
        } else if (this.status.isQuitado()) {
            this.status = tipoValidado.getStatusQuitado();
        }
    }

    public void atualizarCampos(Lancamento novosDados) {
        if (novosDados != null) {
            atualizar(new Atualizacao(
                novosDados.descricao,
                novosDados.dataVencimento,
                novosDados.dataPagamento,
                novosDados.valor,
                novosDados.observacao,
                novosDados.tipo,
                novosDados.categoria,
                novosDados.pessoa
            ));
            if (novosDados.status != null) {
                this.status = validarStatus(novosDados.status, this.tipo);
            }
            if (novosDados.valorPago != null) {
                this.valorPago = novosDados.valorPago;
            }
            if (novosDados.numeroParcela != null) {
                this.numeroParcela = novosDados.numeroParcela;
            }
            if (novosDados.totalParcelas != null) {
                this.totalParcelas = novosDados.totalParcelas;
            }
        }
    }

    public UUID getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public String getObservacao() {
        return observacao;
    }

    public TipoLancamento getTipo() {
        return tipo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public StatusLancamento getStatus() {
        return status;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public Integer getNumeroParcela() {
        return numeroParcela;
    }

    public Integer getTotalParcelas() {
        return totalParcelas;
    }

    public boolean isQuitado() {
        return this.status != null && this.status.isQuitado();
    }

    public boolean isPendente() {
        return this.status != null && this.status.isPendente();
    }

    public boolean isCancelado() {
        return this.status != null && this.status.isCancelado();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        Lancamento lancamento = (Lancamento) o;

        return id != null && id.equals(lancamento.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}

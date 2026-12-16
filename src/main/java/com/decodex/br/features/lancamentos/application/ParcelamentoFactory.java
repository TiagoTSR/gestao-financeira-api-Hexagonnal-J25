package com.decodex.br.features.lancamentos.application;

import com.decodex.br.domain.model.Categoria;
import com.decodex.br.domain.model.Lancamento;
import com.decodex.br.domain.model.Pessoa;
import com.decodex.br.domain.model.StatusLancamento;
import com.decodex.br.features.lancamentos.application.model.LancamentoCreateCommand;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class ParcelamentoFactory {

    private ParcelamentoFactory() {
    }

    public static List<Lancamento> gerarLancamentos(LancamentoCreateCommand dto, Categoria categoria, Pessoa pessoa) {
        int total = (dto.totalParcelas() != null && dto.totalParcelas() > 1) ? dto.totalParcelas() : 1;

        if (total <= 1) {
            return List.of(criarLancamentoUnico(dto, categoria, pessoa));
        }

        return criarLancamentosParcelados(dto, categoria, pessoa, total);
    }

    private static Lancamento criarLancamentoUnico(LancamentoCreateCommand dto, Categoria categoria, Pessoa pessoa) {
        BigDecimal valorPago = dto.valorPago();
        if (valorPago == null && dto.dataPagamento() != null) {
            valorPago = dto.valor();
        }

        int numeroParcela = (dto.numeroParcela() != null) ? dto.numeroParcela() : 1;

        return new Lancamento(new Lancamento.DadosBasicos(null, dto.descricao(), dto.dataVencimento(), dto.dataPagamento(), dto.valor(), dto.observacao(), dto.tipo(), categoria, pessoa), new Lancamento.Detalhes(dto.status(), valorPago, numeroParcela, 1));
    }

    private static List<Lancamento> criarLancamentosParcelados(
            LancamentoCreateCommand dto, Categoria categoria, Pessoa pessoa, int total) {

        BigDecimal valorTotal = dto.valor();
        BigDecimal parcelaBase = valorTotal.divide(BigDecimal.valueOf(total), 2, RoundingMode.HALF_EVEN);
        BigDecimal diferencaCentavos = valorTotal.subtract(parcelaBase.multiply(BigDecimal.valueOf(total)));

        List<Lancamento> parcelas = new ArrayList<>(total);

        for (int i = 1; i <= total; i++) {
            BigDecimal valorDestaParcela = (i == 1) ? parcelaBase.add(diferencaCentavos) : parcelaBase;
            String descricaoParcela = String.format("%s (%d/%d)", dto.descricao(), i, total);
            LocalDate vencimentoParcela = dto.dataVencimento().plusMonths((long) i - 1);
            LocalDate pagamentoParcela = (i == 1) ? dto.dataPagamento() : null;
            BigDecimal valorPago = (pagamentoParcela != null) ? valorDestaParcela : null;
            StatusLancamento statusParcela = (i == 1) ? dto.status() : StatusLancamento.PENDENTE;

            Lancamento parcela = new Lancamento(new Lancamento.DadosBasicos(null, descricaoParcela, vencimentoParcela, pagamentoParcela, valorDestaParcela, dto.observacao(), dto.tipo(), categoria, pessoa), new Lancamento.Detalhes(statusParcela, valorPago, i, total));
            parcelas.add(parcela);
        }

        return parcelas;
    }
}

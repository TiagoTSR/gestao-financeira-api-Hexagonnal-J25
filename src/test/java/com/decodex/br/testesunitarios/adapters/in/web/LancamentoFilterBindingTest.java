package com.decodex.br.testesunitarios.adapters.in.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.decodex.br.application.mapper.LancamentoDTOMapper;
import com.decodex.br.domain.pagination.PageResult;
import com.decodex.br.features.lancamentos.api.LancamentoController;
import com.decodex.br.features.lancamentos.application.model.LancamentoFilterQuery;
import com.decodex.br.features.lancamentos.application.port.in.LancamentoUseCase;

class LancamentoFilterBindingTest {
    @Test
    void preservaParametrosSnakeCaseUsadosPelosFrontends() throws Exception {
        var useCase = mock(LancamentoUseCase.class);
        var mapper = mock(LancamentoDTOMapper.class);
        when(useCase.findAll(any(), any())).thenReturn(new PageResult<>(List.of(), 0, 10, 0, 0));
        var mvc = MockMvcBuilders.standaloneSetup(new LancamentoController(useCase, mapper)).build();
        UUID categoria = UUID.randomUUID();
        UUID pessoa = UUID.randomUUID();

        mvc.perform(get("/lancamentos")
                .param("data_vencimento_de", "2026-01-01")
                .param("data_vencimento_ate", "2026-01-31")
                .param("data_pagamento", "2026-02-01")
                .param("categoria_id", categoria.toString())
                .param("pessoa_id", pessoa.toString()))
                .andExpect(status().isOk());

        var captor = ArgumentCaptor.forClass(LancamentoFilterQuery.class);
        verify(useCase).findAll(captor.capture(), any());
        var filtro = captor.getValue();
        assertThat(filtro.dataVencimentoDe()).isEqualTo(LocalDate.of(2026, 1, 1));
        assertThat(filtro.dataVencimentoAte()).isEqualTo(LocalDate.of(2026, 1, 31));
        assertThat(filtro.dataPagamento()).isEqualTo(LocalDate.of(2026, 2, 1));
        assertThat(filtro.categoriaId()).isEqualTo(categoria);
        assertThat(filtro.pessoaId()).isEqualTo(pessoa);
    }
}

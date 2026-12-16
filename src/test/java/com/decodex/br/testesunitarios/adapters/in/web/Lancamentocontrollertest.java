package com.decodex.br.testesunitarios.adapters.in.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.decodex.br.features.lancamentos.api.LancamentoController;
import com.decodex.br.application.dto.lancamento.LancamentoCreateDTO;
import com.decodex.br.application.dto.lancamento.LancamentoResponseDTO;
import com.decodex.br.application.dto.lancamento.LancamentoUpdateDTO;
import com.decodex.br.application.mapper.LancamentoDTOMapper;
import com.decodex.br.application.dto.lancamento.LancamentoFilter;
import com.decodex.br.domain.model.Categoria;
import com.decodex.br.domain.model.Endereco;
import com.decodex.br.domain.model.Lancamento;
import com.decodex.br.domain.model.Pessoa;
import com.decodex.br.domain.model.TipoLancamento;
import com.decodex.br.domain.pagination.PageRequest;
import com.decodex.br.domain.pagination.PageResult;
import com.decodex.br.features.lancamentos.application.port.in.LancamentoUseCase;
import com.decodex.br.features.lancamentos.application.model.LancamentoFilterQuery;
import com.decodex.br.features.lancamentos.application.model.LancamentoCreateCommand;
import com.decodex.br.features.lancamentos.application.model.LancamentoUpdateCommand;
import com.decodex.br.features.lancamentos.application.model.LancamentoHistoryItem;

@ExtendWith(MockitoExtension.class)
class LancamentoControllerUnitarioTest {

    @Mock private LancamentoUseCase lancamentoInputPort;
    @Spy private LancamentoDTOMapper mapper = LancamentoDTOMapper.INSTANCE;

    @InjectMocks private LancamentoController controller;

    private final UUID lancamentoId = UUID.randomUUID();
    private final UUID categoriaId = UUID.randomUUID();
    private final UUID pessoaId = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
    }

    private Endereco enderecoFake() {
        return new Endereco("Rua X", "123", null, "Bairro Y", "00000-000", "Cidade", "SP");
    }

    private Pessoa pessoaFake() {
        return new Pessoa(pessoaId, "João", enderecoFake(), true);
    }

    private Lancamento lancamentoFake() {
        return new Lancamento(new Lancamento.DadosBasicos(lancamentoId, "Salário", LocalDate.now(), null, BigDecimal.TEN, null, TipoLancamento.RECEITA, new Categoria(categoriaId, "Renda"), pessoaFake()), null);
    }

    @Test
    @DisplayName("Deve retornar lista paginada de lançamentos com status 200")
    void findAll_deveRetornar200() {
        PageResult<Lancamento> pageResult = new PageResult<>(
            List.of(lancamentoFake()), 0, 10, 1L, 1
        );
        when(lancamentoInputPort.findAll(any(LancamentoFilterQuery.class), any(PageRequest.class)))
            .thenReturn(pageResult);

        LancamentoFilter filter = new LancamentoFilter();
        ResponseEntity<PageResult<LancamentoResponseDTO>> response = controller.findAll(0, 10, filter);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().content().size());
        assertEquals(0, response.getBody().page());
        assertEquals(10, response.getBody().size());
        assertEquals("Salário", response.getBody().content().get(0).descricao());
    }

    @Test
    @DisplayName("Deve retornar lançamento por ID com status 200")
    void findById_deveRetornar200() {
        when(lancamentoInputPort.findById(lancamentoId)).thenReturn(lancamentoFake());

        ResponseEntity<LancamentoResponseDTO> response = controller.findById(lancamentoId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Salário", response.getBody().descricao());
    }

    @Test
    @DisplayName("Deve criar lançamento e retornar status 201")
    void create_deveRetornar201() {
        LancamentoCreateDTO dto = new LancamentoCreateDTO(
            "Salário", LocalDate.now(), null, BigDecimal.TEN, null, TipoLancamento.RECEITA, categoriaId, pessoaId
        );
        when(lancamentoInputPort.create(any(LancamentoCreateCommand.class))).thenReturn(lancamentoFake());

        ResponseEntity<LancamentoResponseDTO> response = controller.create(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getHeaders().getLocation());
    }

    @Test
    @DisplayName("Deve atualizar lançamento e retornar status 200")
    void update_deveRetornar200() {
        LancamentoUpdateDTO dto = new LancamentoUpdateDTO(
            "Salário", LocalDate.now(), null, BigDecimal.TEN, null, TipoLancamento.RECEITA, categoriaId, pessoaId
        );
        when(lancamentoInputPort.update(eq(lancamentoId), any(LancamentoUpdateCommand.class))).thenReturn(lancamentoFake());

        ResponseEntity<LancamentoResponseDTO> response = controller.update(lancamentoId, dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    @DisplayName("Deve deletar lançamento e retornar status 204")
    void delete_deveRetornar204() {
        doNothing().when(lancamentoInputPort).delete(lancamentoId);
        ResponseEntity<Void> response = controller.delete(lancamentoId);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    @DisplayName("Deve quitar lançamento e retornar status 200")
    void quitar_deveRetornar200() {
        com.decodex.br.application.dto.lancamento.LancamentoBaixaDTO baixaDTO =
            new com.decodex.br.application.dto.lancamento.LancamentoBaixaDTO(LocalDate.now(), BigDecimal.TEN);
        when(lancamentoInputPort.quitar(eq(lancamentoId), any())).thenReturn(lancamentoFake());

        ResponseEntity<LancamentoResponseDTO> response = controller.quitar(lancamentoId, baixaDTO);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Deve cancelar lançamento e retornar status 200")
    void cancelar_deveRetornar200() {
        when(lancamentoInputPort.cancelar(eq(lancamentoId))).thenReturn(lancamentoFake());

        ResponseEntity<LancamentoResponseDTO> response = controller.cancelar(lancamentoId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Deve reabrir lançamento e retornar status 200")
    void reabrir_deveRetornar200() {
        when(lancamentoInputPort.reabrir(eq(lancamentoId))).thenReturn(lancamentoFake());

        ResponseEntity<LancamentoResponseDTO> response = controller.reabrir(lancamentoId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Deve buscar histórico de auditoria e retornar status 200")
    void findHistorico_deveRetornar200() {
        var itemHistorico = new LancamentoHistoryItem(
                1L, java.time.LocalDateTime.now(), "admin", "CRIACAO", lancamentoId,
                "Cinema", new BigDecimal("50.00"), TipoLancamento.DESPESA,
                com.decodex.br.domain.model.StatusLancamento.PENDENTE,
                LocalDate.of(2025, 6, 10), null, null, 1, 1
        );
        when(lancamentoInputPort.findHistorico(eq(lancamentoId))).thenReturn(List.of(itemHistorico));

        var response = controller.findHistorico(lancamentoId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("admin", response.getBody().get(0).usuario());
    }
}
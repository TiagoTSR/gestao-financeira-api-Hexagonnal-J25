package com.decodex.br.features.lancamentos.api;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.decodex.br.application.dto.lancamento.LancamentoCreateDTO;
import com.decodex.br.application.dto.lancamento.LancamentoResponseDTO;
import com.decodex.br.application.dto.lancamento.LancamentoUpdateDTO;
import com.decodex.br.application.mapper.LancamentoDTOMapper;
import com.decodex.br.application.dto.lancamento.LancamentoFilter;
import com.decodex.br.domain.model.Lancamento;
import com.decodex.br.domain.pagination.PageRequest;
import com.decodex.br.domain.pagination.PageResult;
import com.decodex.br.features.lancamentos.application.port.in.LancamentoUseCase;
import com.decodex.br.features.lancamentos.application.model.LancamentoBaixaCommand;
import com.decodex.br.features.lancamentos.application.model.LancamentoCreateCommand;
import com.decodex.br.features.lancamentos.application.model.LancamentoFilterQuery;
import com.decodex.br.features.lancamentos.application.model.LancamentoUpdateCommand;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/lancamentos")
public class LancamentoController implements LancamentoControllerDoc {

    private final LancamentoUseCase lancamentoInputPort;
    private final LancamentoDTOMapper mapper;

    public LancamentoController(
            LancamentoUseCase lancamentoInputPort,
            LancamentoDTOMapper mapper) {
        this.lancamentoInputPort = lancamentoInputPort;
        this.mapper = mapper;
    }

    @org.springframework.web.bind.annotation.ModelAttribute("lancamentoFilter")
    public LancamentoFilter criarFiltroComAliases(
            @RequestParam(name = "data_vencimento_de", required = false)
            @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate inicio,
            @RequestParam(name = "data_vencimento_ate", required = false)
            @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate fim,
            @RequestParam(name = "data_pagamento", required = false)
            @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate pagamento,
            @RequestParam(name = "categoria_id", required = false) java.util.UUID categoriaId,
            @RequestParam(name = "pessoa_id", required = false) java.util.UUID pessoaId) {
        LancamentoFilter filtro = new LancamentoFilter();
        filtro.setDataVencimentoDe(inicio);
        filtro.setDataVencimentoAte(fim);
        filtro.setDataPagamento(pagamento);
        filtro.setCategoriaId(categoriaId);
        filtro.setPessoaId(pessoaId);
        return filtro;
    }

    @GetMapping(value = {"", "/paginada"})
    public ResponseEntity<PageResult<LancamentoResponseDTO>> findAll(
            LancamentoFilter filter,
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "pagina", required = false) Integer pagina,
            @RequestParam(name = "size", required = false) Integer size,
            @RequestParam(name = "tamanho", required = false) Integer tamanho,
            @RequestParam(name = "sort", required = false) String sort,
            @RequestParam(name = "ordenar_por", required = false) String ordenarPor,
            @RequestParam(name = "direction", required = false) String direction,
            @RequestParam(name = "direcao", required = false) String direcao) {

        int resolvedPage = page != null ? page : java.util.Objects.requireNonNullElse(pagina, 0);
        int resolvedSize = size != null ? size : java.util.Objects.requireNonNullElse(tamanho, 10);
        String resolvedSort = sort != null ? sort : ordenarPor;
        String resolvedDir = direction != null ? direction : direcao;

        PageRequest pageRequest = PageRequest.of(resolvedPage, resolvedSize, resolvedSort, resolvedDir);
        LancamentoFilterQuery query = filter == null
                ? null
                : new LancamentoFilterQuery(
                        filter.getDescricao(),
                        filter.getDataVencimento(),
                        filter.getDataVencimentoDe(),
                        filter.getDataVencimentoAte(),
                        filter.getDataPagamento(),
                        filter.getValor(),
                        filter.getObservacao(),
                        filter.getTipo(),
                        filter.getStatus(),
                        filter.getNomeCategoria(),
                        filter.getNomePessoa(),
                        filter.getCategoriaId(),
                        filter.getPessoaId());
        return ResponseEntity.ok(lancamentoInputPort.findAll(query, pageRequest)
                .map(mapper::toDTO));
    }

    @Override
    public ResponseEntity<PageResult<LancamentoResponseDTO>> findAll(
            LancamentoFilter filter,
            int page,
            int size,
            String sort,
            String direction) {
        return findAll(filter, page, null, size, null, sort, null, direction, null);
    }

    // Sobrecarga de conveniência para uso programático e testes unitários
    public ResponseEntity<PageResult<LancamentoResponseDTO>> findAll(
            int page,
            int size,
            LancamentoFilter filter) {
        return findAll(filter, page, size, null, null);
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<LancamentoResponseDTO> findById(@PathVariable java.util.UUID id) {
        Lancamento lancamento = lancamentoInputPort.findById(id);
        return ResponseEntity.ok(mapper.toDTO(lancamento));
    }

    @Override
    @PostMapping
    public ResponseEntity<LancamentoResponseDTO> create(@RequestBody @Valid LancamentoCreateDTO dto) {
        Lancamento lancamento = lancamentoInputPort.create(toCommand(dto));

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(lancamento.getId())
            .toUri();

        return ResponseEntity.created(location).body(mapper.toDTO(lancamento));
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<LancamentoResponseDTO> update(
            @PathVariable java.util.UUID id,
            @RequestBody @Valid LancamentoUpdateDTO dto) {

        Lancamento atualizado = lancamentoInputPort.update(id, new LancamentoUpdateCommand(
                dto.descricao(),
                dto.dataVencimento(),
                dto.dataPagamento(),
                dto.valor(),
                dto.observacao(),
                dto.tipo(),
                dto.categoriaId(),
                dto.pessoaId()));

        return ResponseEntity.ok(mapper.toDTO(atualizado));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable java.util.UUID id) {
        lancamentoInputPort.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @org.springframework.web.bind.annotation.PatchMapping("/{id}/quitar")
    public ResponseEntity<LancamentoResponseDTO> quitar(
            @PathVariable java.util.UUID id,
            @RequestBody(required = false) com.decodex.br.application.dto.lancamento.LancamentoBaixaDTO baixaDTO) {
        LancamentoBaixaCommand command = baixaDTO == null
                ? null
                : new LancamentoBaixaCommand(baixaDTO.dataPagamento(), baixaDTO.valorPago());
        Lancamento quitado = lancamentoInputPort.quitar(id, command);
        return ResponseEntity.ok(mapper.toDTO(quitado));
    }

    @Override
    @org.springframework.web.bind.annotation.PatchMapping("/{id}/cancelar")
    public ResponseEntity<LancamentoResponseDTO> cancelar(@PathVariable java.util.UUID id) {
        Lancamento cancelado = lancamentoInputPort.cancelar(id);
        return ResponseEntity.ok(mapper.toDTO(cancelado));
    }

    @Override
    @org.springframework.web.bind.annotation.PatchMapping("/{id}/reabrir")
    public ResponseEntity<LancamentoResponseDTO> reabrir(@PathVariable java.util.UUID id) {
        Lancamento reaberto = lancamentoInputPort.reabrir(id);
        return ResponseEntity.ok(mapper.toDTO(reaberto));
    }

    @Override
    @GetMapping("/{id}/historico")
    public ResponseEntity<java.util.List<com.decodex.br.application.dto.lancamento.LancamentoHistoricoDTO>> findHistorico(
            @PathVariable java.util.UUID id) {
        java.util.List<com.decodex.br.application.dto.lancamento.LancamentoHistoricoDTO> historico =
                lancamentoInputPort.findHistorico(id).stream()
                        .map(item -> new com.decodex.br.application.dto.lancamento.LancamentoHistoricoDTO(
                                item.revisao(),
                                item.dataRevisao(),
                                item.usuario(),
                                item.operacao(),
                                item.id(),
                                item.descricao(),
                                item.valor(),
                                item.tipo(),
                                item.status(),
                                item.dataVencimento(),
                                item.dataPagamento(),
                                item.valorPago(),
                                item.numeroParcela(),
                                item.totalParcelas()))
                        .toList();
        return ResponseEntity.ok(historico);
    }

    private LancamentoCreateCommand toCommand(LancamentoCreateDTO dto) {
        return new LancamentoCreateCommand(
                dto.descricao(),
                dto.dataVencimento(),
                dto.dataPagamento(),
                dto.valor(),
                dto.observacao(),
                dto.tipo(),
                dto.categoriaId(),
                dto.pessoaId(),
                dto.status(),
                dto.valorPago(),
                dto.numeroParcela(),
                dto.totalParcelas());
    }
}
package com.decodex.br.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

import com.decodex.br.application.dto.categoria.CategoriaResponseDTO;
import com.decodex.br.application.dto.lancamento.LancamentoCreateDTO;
import com.decodex.br.application.dto.lancamento.LancamentoResponseDTO;
import com.decodex.br.application.dto.lancamento.LancamentoUpdateDTO;
import com.decodex.br.application.dto.pessoa.PessoaResumoDTO;
import com.decodex.br.domain.model.Categoria;
import com.decodex.br.domain.model.Lancamento;
import com.decodex.br.domain.model.Pessoa;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LancamentoDTOMapper {

    LancamentoDTOMapper INSTANCE = Mappers.getMapper(LancamentoDTOMapper.class);

    default Lancamento toDomain(LancamentoCreateDTO dto, Categoria categoria, Pessoa pessoa) {
        if (dto == null) return null;
        return toDomainInternal(dto, categoria, pessoa);
    }

    default Lancamento toDomain(LancamentoUpdateDTO dto, Categoria categoria, Pessoa pessoa) {
        if (dto == null) return null;
        return toDomainInternal(dto, categoria, pessoa);
    }

    default Lancamento toDomainInternal(LancamentoCreateDTO dto, Categoria categoria, Pessoa pessoa) {
        if (dto == null) return null;
        Lancamento.DadosBasicos dados = new Lancamento.DadosBasicos(null,
                dto.descricao(), dto.dataVencimento(),
                dto.dataPagamento(), dto.valor(),
                dto.observacao(), dto.tipo(), categoria, pessoa);
        Lancamento.Detalhes detalhes = new Lancamento.Detalhes(dto.status(),
                dto.valorPago(), dto.numeroParcela(),
                dto.totalParcelas());
        return new Lancamento(dados, detalhes);
    }

    default Lancamento toDomainInternal(LancamentoUpdateDTO dto, Categoria categoria, Pessoa pessoa) {
        if (dto == null) return null;
        Lancamento.DadosBasicos dados = new Lancamento.DadosBasicos(null,
                dto.descricao(), dto.dataVencimento(),
                dto.dataPagamento(), dto.valor(),
                dto.observacao(), dto.tipo(), categoria, pessoa);
        return new Lancamento(dados, new Lancamento.Detalhes(null, null, null, null));
    }

    @Mapping(target = "categoria", source = "categoria")
    @Mapping(target = "pessoa", source = "pessoa")
    LancamentoResponseDTO toDTO(Lancamento lancamento);

    default CategoriaResponseDTO toCategoriaDTO(Categoria categoria) {
        return CategoriaResponseDTO.from(categoria);
    }

    default PessoaResumoDTO toPessoaResumoDTO(Pessoa pessoa) {
        return PessoaResumoDTO.from(pessoa);
    }
}
package com.decodex.br.features.relatorios.application.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.decodex.br.domain.model.StatusRelatorio;

public record RelatorioSolicitacao(
        UUID protocolo,
        UUID tenantId,
        String tipoFormato,
        LocalDate dataInicio,
        LocalDate dataFim,
        StatusRelatorio status,
        byte[] conteudo,
        String nomeArquivo,
        String contentType,
        String mensagemErro,
        LocalDateTime dataSolicitacao,
        LocalDateTime dataConclusao) {

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof RelatorioSolicitacao(var outroProtocolo, var outroTenantId, var outroTipoFormato, var outroDataInicio, var outroDataFim, var outroStatus, var outroConteudo, var outroNomeArquivo, var outroContentType, var outroMensagemErro, var outroDataSolicitacao, var outroDataConclusao))) return false;
        return java.util.Objects.equals(protocolo, outroProtocolo)
                && java.util.Objects.equals(tenantId, outroTenantId)
                && java.util.Objects.equals(tipoFormato, outroTipoFormato)
                && java.util.Objects.equals(dataInicio, outroDataInicio)
                && java.util.Objects.equals(dataFim, outroDataFim)
                && java.util.Objects.equals(status, outroStatus)
                && java.util.Arrays.equals(conteudo, outroConteudo)
                && java.util.Objects.equals(nomeArquivo, outroNomeArquivo)
                && java.util.Objects.equals(contentType, outroContentType)
                && java.util.Objects.equals(mensagemErro, outroMensagemErro)
                && java.util.Objects.equals(dataSolicitacao, outroDataSolicitacao)
                && java.util.Objects.equals(dataConclusao, outroDataConclusao);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(protocolo, tenantId, tipoFormato, dataInicio, dataFim, status, java.util.Arrays.hashCode(conteudo), nomeArquivo, contentType, mensagemErro, dataSolicitacao, dataConclusao);
    }

    @Override
    public String toString() {
        return "RelatorioSolicitacao[" + "protocolo=" + protocolo + ", " + "tenantId=" + tenantId + ", " + "tipoFormato=" + tipoFormato + ", " + "dataInicio=" + dataInicio + ", " + "dataFim=" + dataFim + ", " + "status=" + status + ", " + "conteudo=" + java.util.Arrays.toString(conteudo) + ", " + "nomeArquivo=" + nomeArquivo + ", " + "contentType=" + contentType + ", " + "mensagemErro=" + mensagemErro + ", " + "dataSolicitacao=" + dataSolicitacao + ", " + "dataConclusao=" + dataConclusao + "]";
    }
}

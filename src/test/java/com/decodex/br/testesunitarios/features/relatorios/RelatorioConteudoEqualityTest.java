package com.decodex.br.testesunitarios.features.relatorios;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.decodex.br.application.dto.relatorio.RelatorioDownloadDTO;
import com.decodex.br.features.relatorios.application.model.RelatorioFile;
import com.decodex.br.features.relatorios.application.model.RelatorioSolicitacao;

class RelatorioConteudoEqualityTest {
    @Test
    void comparaArquivosPeloConteudoEmVezDaReferenciaDoArray() {
        var a = new RelatorioFile(new byte[] {1, 2}, "relatorio", "application/pdf");
        var b = new RelatorioFile(new byte[] {1, 2}, "relatorio", "application/pdf");
        assertThat(a).isEqualTo(b).hasSameHashCodeAs(b);
        assertThat(a).isNotEqualTo(new RelatorioFile(new byte[] {1, 3}, "relatorio", "application/pdf"));
        assertThat(a.toString()).contains("[1, 2]");

        var downloadA = new RelatorioDownloadDTO(new byte[] {1, 2}, "relatorio", "application/pdf");
        var downloadB = new RelatorioDownloadDTO(new byte[] {1, 2}, "relatorio", "application/pdf");
        assertThat(downloadA).isEqualTo(downloadB).hasSameHashCodeAs(downloadB);
    }

    @Test
    void comparaSolicitacoesIncluindoOConteudo() {
        var a = new RelatorioSolicitacao(null, null, null, null, null, null,
                new byte[] {1, 2}, null, null, null, null, null);
        var b = new RelatorioSolicitacao(null, null, null, null, null, null,
                new byte[] {1, 2}, null, null, null, null, null);
        var diferente = new RelatorioSolicitacao(null, null, null, null, null, null,
                new byte[] {2, 1}, null, null, null, null, null);
        assertThat(a).isEqualTo(b).hasSameHashCodeAs(b).isNotEqualTo(diferente);
    }
}

package com.decodex.br.features.relatorios.application.model;

public record RelatorioFile(byte[] conteudo, String nomeArquivo, String contentType) {

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof RelatorioFile(var outroConteudo, var outroNomeArquivo, var outroContentType))) return false;
        return java.util.Arrays.equals(conteudo, outroConteudo)
                && java.util.Objects.equals(nomeArquivo, outroNomeArquivo)
                && java.util.Objects.equals(contentType, outroContentType);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(java.util.Arrays.hashCode(conteudo), nomeArquivo, contentType);
    }

    @Override
    public String toString() {
        return "RelatorioFile[" + "conteudo=" + java.util.Arrays.toString(conteudo) + ", " + "nomeArquivo=" + nomeArquivo + ", " + "contentType=" + contentType + "]";
    }
}

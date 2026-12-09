package dto;

public record ProcessoResumoDTO(String numero, String dataAbertura, String tribunal, String cliente,
        String parteContraria, String fase, String situacao, String totalCustas) {
}

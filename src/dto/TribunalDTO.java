package dto;

public record TribunalDTO(String sigla, String descricao, String secao) {
    /** Chave de seleção, no mesmo formato de Tribunal.toString(). */
    public String identificacao() {
        return sigla + " - " + secao;
    }
}

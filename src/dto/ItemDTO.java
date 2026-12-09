package dto;

import java.util.Objects;

/** Par chave/rótulo para as caixas de seleção: a View não precisa conhecer o modelo. */
public record ItemDTO(String chave, String rotulo) {
    public ItemDTO {
        Objects.requireNonNull(chave);
        Objects.requireNonNull(rotulo);
    }

    @Override
    public String toString() {
        return rotulo;
    }
}

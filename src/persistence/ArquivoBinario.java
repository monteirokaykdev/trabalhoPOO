package persistence;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import exception.PersistenciaException;

/** Grava e lê um objeto serializável. Genérico: não depende do modelo. */
public class ArquivoBinario<T extends Serializable> {
    private final Path arquivo;

    public ArquivoBinario(Path arquivo) {
        this.arquivo = arquivo.toAbsolutePath();
    }

    public boolean existe() {
        return Files.exists(arquivo);
    }

    /** Escreve em um temporário e só então substitui o original. */
    public void salvar(T objeto) {
        Path temporario = arquivo.resolveSibling(arquivo.getFileName() + ".tmp");
        try {
            Files.createDirectories(arquivo.getParent());
            try (ObjectOutputStream saida = new ObjectOutputStream(Files.newOutputStream(temporario))) {
                saida.writeObject(objeto);
            }
            Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível salvar o arquivo " + arquivo, e);
        }
    }

    @SuppressWarnings("unchecked")
    public T carregar() {
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(arquivo))) {
            return (T) entrada.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new PersistenciaException("Não foi possível ler o arquivo " + arquivo, e);
        }
    }
}

package main;

import java.nio.file.Path;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import control.Repositorio;
import exception.PersistenciaException;
import view.MenuView;

public class Main {
    /** Argumento opcional: caminho do arquivo binário (padrão: escritorio.dat). */
    public static void main(String[] args) {
        Path arquivo = Path.of(args.length > 0 ? args[0] : "escritorio.dat");
        SwingUtilities.invokeLater(() -> {
            try {
                new MenuView(new Repositorio(arquivo)).setVisible(true);
            } catch (PersistenciaException e) {
                // não abre o sistema para não sobrescrever um arquivo que não pôde ser lido
                JOptionPane.showMessageDialog(null, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

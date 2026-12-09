package view;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;

import control.AdvogadoController;
import control.AudienciaController;
import control.DespesaController;
import control.PessoaFisicaController;
import control.PessoaJuridicaController;
import control.ProcessoController;
import control.Repositorio;
import control.TribunalController;

public class MenuView extends JFrame {
    private static final long serialVersionUID = 1L;

    public MenuView(Repositorio repo) {
        super("Escritório de Advocacia");

        JMenu cadastros = new JMenu("Cadastros");
        item(cadastros, "Pessoa Física",
                () -> new PessoaFisicaView(this, new PessoaFisicaController(repo)).exibir(760, 500));
        item(cadastros, "Pessoa Jurídica",
                () -> new PessoaJuridicaView(this, new PessoaJuridicaController(repo)).exibir(900, 500));
        item(cadastros, "Advogado",
                () -> new AdvogadoView(this, new AdvogadoController(repo)).exibir(800, 520));
        item(cadastros, "Tribunal",
                () -> new TribunalView(this, new TribunalController(repo)).exibir(700, 440));

        JMenu processos = new JMenu("Processos");
        item(processos, "Processos",
                () -> new ProcessoView(this, new ProcessoController(repo)).exibir(1150, 560));
        item(processos, "Audiências",
                () -> new AudienciaView(this, new AudienciaController(repo)).exibir(820, 500));
        item(processos, "Despesas",
                () -> new DespesaView(this, new DespesaController(repo)).exibir(820, 500));

        JMenu arquivo = new JMenu("Arquivo");
        item(arquivo, "Sair", this::dispose);

        JMenuBar barra = new JMenuBar();
        barra.add(arquivo);
        barra.add(cadastros);
        barra.add(processos);
        setJMenuBar(barra);

        add(new JLabel("Controle de Processos", SwingConstants.CENTER), BorderLayout.CENTER);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(640, 400);
        setLocationRelativeTo(null);
    }

    private static void item(JMenu menu, String texto, Runnable acao) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(e -> acao.run());
        menu.add(item);
    }
}

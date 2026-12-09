package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.util.List;
import java.util.function.Function;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import exception.PersistenciaException;
import exception.RegraNegocioException;
import dto.ItemDTO;

/** Montagem de formulário, tabela e tratamento de erros comuns a todas as janelas. */
abstract class BaseView extends JDialog {
    private static final long serialVersionUID = 1L;

    private final JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 6));
    private final JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));

    BaseView(Frame dona, String titulo) {
        super(dona, titulo, true);
        formulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        JPanel topo = new JPanel(new BorderLayout());
        topo.add(formulario, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);
        add(topo, BorderLayout.NORTH);
    }

    <C extends JComponent> C campo(String rotulo, C componente) {
        formulario.add(new JLabel(rotulo));
        formulario.add(componente);
        return componente;
    }

    void botao(String texto, Runnable acao) {
        JButton botao = new JButton(texto);
        botao.addActionListener(e -> executar(acao));
        botoes.add(botao);
    }

    void executar(Runnable acao) {
        try {
            acao.run();
        } catch (RegraNegocioException | PersistenciaException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    boolean confirmar(String pergunta) {
        return JOptionPane.showConfirmDialog(this, pergunta, "Confirmação",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    void exibir(int largura, int altura) {
        setSize(largura, altura);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    static JTable tabela(String... colunas) {
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return tabela;
    }

    /** Cada DTO vira uma linha; "colunas" diz quais campos aparecem e em que ordem. */
    static <T> void preencher(JTable tabela, List<T> registros, Function<T, Object[]> colunas) {
        DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
        modelo.setRowCount(0);
        registros.forEach(r -> modelo.addRow(colunas.apply(r)));
    }

    static void preencher(JComboBox<ItemDTO> combo, List<ItemDTO> itens) {
        combo.removeAllItems();
        itens.forEach(combo::addItem);
        combo.setSelectedIndex(-1);
    }

    /** Chave do item selecionado ou null (o Controller valida). */
    static String chave(JComboBox<ItemDTO> combo) {
        ItemDTO item = (ItemDTO) combo.getSelectedItem();
        return item == null ? null : item.chave();
    }

    static void selecionar(JComboBox<ItemDTO> combo, String chave) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).chave().equals(chave)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    /** Valor da primeira coluna (identificador) da linha selecionada. */
    static String selecionado(JTable tabela) {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            throw new RegraNegocioException("Selecione um registro na tabela.");
        }
        return (String) tabela.getValueAt(linha, 0);
    }
}

package view;

import dto.CustaDTO;
import dto.HonorarioDTO;
import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import control.DespesaController;
import dto.ItemDTO;

public class DespesaView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JComboBox<ItemDTO> processo = campo("Processo:", new JComboBox<>());
    private final JTextField data = campo("Data (dd/mm/aaaa):", new JTextField());
    private final JTextField descricao = campo("Descrição (custa):", new JTextField());
    private final JComboBox<ItemDTO> advogado = campo("Advogado (honorário):", new JComboBox<>());
    private final JTextField valor = campo("Valor R$:", new JTextField());
    private final DefaultListModel<String> lancamentos = new DefaultListModel<>();
    private final JLabel total = new JLabel(" ");
    private final transient DespesaController controller;

    public DespesaView(Frame dona, DespesaController controller) {
        super(dona, "Despesas");
        this.controller = controller;
        preencher(processo, controller.opcoesProcesso());
        preencher(advogado, controller.opcoesAdvogado());
        processo.addActionListener(e -> executar(this::atualizar));
        botao("Lançar custa", () -> {
            controller.cadastrarCusta(new CustaDTO(chave(processo), data.getText(), descricao.getText(),
                    valor.getText()));
            limpar();
        });
        botao("Lançar honorário", () -> {
            controller.cadastrarHonorario(new HonorarioDTO(chave(processo), data.getText(), chave(advogado),
                    valor.getText()));
            limpar();
        });
        total.setBorder(BorderFactory.createEmptyBorder(6, 10, 8, 10));
        add(new JScrollPane(new JList<>(lancamentos)), BorderLayout.CENTER);
        add(total, BorderLayout.SOUTH);
    }

    private void limpar() {
        data.setText("");
        descricao.setText("");
        valor.setText("");
        advogado.setSelectedIndex(-1);
        atualizar();
    }

    private void atualizar() {
        lancamentos.clear();
        total.setText(" ");
        if (chave(processo) != null) {
            controller.listar(chave(processo)).forEach(lancamentos::addElement);
            total.setText("Total de despesas: " + controller.total(chave(processo)));
        }
    }
}

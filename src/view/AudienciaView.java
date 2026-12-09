package view;

import dto.AudienciaDTO;
import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import control.AudienciaController;
import dto.ItemDTO;

public class AudienciaView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JComboBox<ItemDTO> processo = campo("Processo:", new JComboBox<>());
    private final JTextField data = campo("Data (dd/mm/aaaa):", new JTextField());
    private final JComboBox<ItemDTO> advogado = campo("Advogado:", new JComboBox<>());
    private final JTextField recomendacao = campo("Recomendação do tribunal:", new JTextField());
    private final JTextField honorario = campo("Honorário R$ (opcional):", new JTextField());
    private final DefaultListModel<String> historico = new DefaultListModel<>();
    private final transient AudienciaController controller;

    public AudienciaView(Frame dona, AudienciaController controller) {
        super(dona, "Audiências");
        this.controller = controller;
        preencher(processo, controller.opcoesProcesso());
        preencher(advogado, controller.opcoesAdvogado());
        processo.addActionListener(e -> executar(this::atualizar));
        botao("Registrar audiência", () -> {
            controller.cadastrar(new AudienciaDTO(chave(processo), data.getText(), chave(advogado),
                    recomendacao.getText(), honorario.getText()));
            data.setText("");
            recomendacao.setText("");
            honorario.setText("");
            atualizar();
        });
        add(new JScrollPane(new JList<>(historico)), BorderLayout.CENTER);
    }

    private void atualizar() {
        historico.clear();
        if (chave(processo) != null) {
            controller.listar(chave(processo)).forEach(historico::addElement);
        }
    }
}

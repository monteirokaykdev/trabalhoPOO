package view;

import dto.TribunalDTO;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import control.TribunalController;

public class TribunalView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JTextField sigla = campo("Sigla:", new JTextField());
    private final JTextField descricao = campo("Descrição:", new JTextField());
    private final JTextField secao = campo("Seção:", new JTextField());
    private final JTable tabela = tabela("Identificação", "Sigla", "Descrição", "Seção");
    private final transient TribunalController controller;

    private transient List<TribunalDTO> registros;

    public TribunalView(Frame dona, TribunalController controller) {
        super(dona, "Tribunais");
        this.controller = controller;
        botao("Cadastrar", () -> {
            controller.cadastrar(new TribunalDTO(sigla.getText(), descricao.getText(), secao.getText()));
            sigla.setText("");
            descricao.setText("");
            secao.setText("");
            atualizar();
        });
        botao("Excluir", () -> {
            String chave = selecionado(tabela);
            if (confirmar("Excluir o tribunal selecionado?")) {
                controller.excluir(chave);
                atualizar();
            }
        });
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        atualizar();
    }

    private void atualizar() {
        registros = controller.listar();
        preencher(tabela, registros, r -> new Object[] { r.identificacao(), r.sigla(), r.descricao(), r.secao() });
    }
}

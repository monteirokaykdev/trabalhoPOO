package view;

import dto.AdvogadoDTO;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import control.AdvogadoController;

public class AdvogadoView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JTextField nome = campo("Nome:", new JTextField());
    private final JTextField email = campo("E-mail:", new JTextField());
    private final JTextField telefone = campo("Telefone:", new JTextField());
    private final JTextField cpf = campo("CPF:", new JTextField());
    private final JTextField registro = campo("Registro (OAB):", new JTextField());
    private final JTable tabela = tabela("CPF", "Nome", "E-mail", "Telefone", "Registro");
    private final transient AdvogadoController controller;

    private transient List<AdvogadoDTO> registros;

    public AdvogadoView(Frame dona, AdvogadoController controller) {
        super(dona, "Advogados");
        this.controller = controller;
        botao("Limpar", this::limpar);
        botao("Cadastrar", () -> {
            controller.cadastrar(lerFormulario(cpf.getText()));
            atualizar();
        });
        botao("Alterar", () -> {
            controller.alterar(lerFormulario(selecionado(tabela)));
            atualizar();
        });
        botao("Excluir", () -> {
            String chave = selecionado(tabela);
            if (confirmar("Excluir o advogado selecionado?")) {
                controller.excluir(chave);
                atualizar();
            }
        });
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int i = tabela.getSelectedRow();
            cpf.setEditable(i < 0);
            registro.setEditable(i < 0);
            if (i >= 0) {
                AdvogadoDTO r = registros.get(i);
                cpf.setText(r.cpf());
                nome.setText(r.nome());
                email.setText(r.email());
                telefone.setText(r.telefone());
                registro.setText(r.registro());
            }
        });
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        atualizar();
    }

    private AdvogadoDTO lerFormulario(String chave) {
        return new AdvogadoDTO(chave, nome.getText(), email.getText(), telefone.getText(), registro.getText());
    }

    private void atualizar() {
        registros = controller.listar();
        preencher(tabela, registros, r -> new Object[] { r.cpf(), r.nome(), r.email(), r.telefone(), r.registro() });
        limpar();
    }

    private void limpar() {
        tabela.clearSelection();
        nome.setText("");
        email.setText("");
        telefone.setText("");
        cpf.setText("");
        registro.setText("");
        cpf.setEditable(true);
        registro.setEditable(true);
    }
}

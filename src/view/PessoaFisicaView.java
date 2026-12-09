package view;

import dto.PessoaFisicaDTO;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import control.PessoaFisicaController;

public class PessoaFisicaView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JTextField nome = campo("Nome:", new JTextField());
    private final JTextField email = campo("E-mail:", new JTextField());
    private final JTextField telefone = campo("Telefone:", new JTextField());
    private final JTextField cpf = campo("CPF:", new JTextField());
    private final JTable tabela = tabela("CPF", "Nome", "E-mail", "Telefone");
    private final transient PessoaFisicaController controller;

    private transient List<PessoaFisicaDTO> registros;

    public PessoaFisicaView(Frame dona, PessoaFisicaController controller) {
        super(dona, "Pessoas Físicas");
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
            if (confirmar("Excluir a pessoa selecionada?")) {
                controller.excluir(chave);
                atualizar();
            }
        });
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int i = tabela.getSelectedRow();
            cpf.setEditable(i < 0);
            if (i >= 0) {
                PessoaFisicaDTO r = registros.get(i);
                cpf.setText(r.cpf());
                nome.setText(r.nome());
                email.setText(r.email());
                telefone.setText(r.telefone());
            }
        });
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        atualizar();
    }

    private PessoaFisicaDTO lerFormulario(String chave) {
        return new PessoaFisicaDTO(chave, nome.getText(), email.getText(), telefone.getText());
    }

    private void atualizar() {
        registros = controller.listar();
        preencher(tabela, registros, r -> new Object[] { r.cpf(), r.nome(), r.email(), r.telefone() });
        limpar();
    }

    private void limpar() {
        tabela.clearSelection();
        nome.setText("");
        email.setText("");
        telefone.setText("");
        cpf.setText("");
        cpf.setEditable(true);
    }
}

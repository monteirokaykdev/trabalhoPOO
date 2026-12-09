package view;

import dto.PessoaJuridicaDTO;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import control.PessoaJuridicaController;
import dto.ItemDTO;

public class PessoaJuridicaView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JTextField nome = campo("Razão social:", new JTextField());
    private final JTextField email = campo("E-mail:", new JTextField());
    private final JTextField telefone = campo("Telefone:", new JTextField());
    private final JTextField cnpj = campo("CNPJ:", new JTextField());
    private final JComboBox<ItemDTO> preposto = campo("Preposto:", new JComboBox<>());
    private final JTable tabela = tabela("CNPJ", "Razão social", "E-mail", "Telefone", "Preposto");
    private final transient PessoaJuridicaController controller;

    private transient List<PessoaJuridicaDTO> registros;

    public PessoaJuridicaView(Frame dona, PessoaJuridicaController controller) {
        super(dona, "Pessoas Jurídicas");
        this.controller = controller;
        preencher(preposto, controller.opcoesPreposto());
        botao("Limpar", this::limpar);
        botao("Cadastrar", () -> {
            controller.cadastrar(lerFormulario(cnpj.getText()));
            atualizar();
        });
        botao("Alterar", () -> {
            controller.alterar(lerFormulario(selecionado(tabela)));
            atualizar();
        });
        botao("Excluir", () -> {
            String chave = selecionado(tabela);
            if (confirmar("Excluir a empresa selecionada?")) {
                controller.excluir(chave);
                atualizar();
            }
        });
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int i = tabela.getSelectedRow();
            cnpj.setEditable(i < 0);
            if (i >= 0) {
                PessoaJuridicaDTO r = registros.get(i);
                cnpj.setText(r.cnpj());
                nome.setText(r.nome());
                email.setText(r.email());
                telefone.setText(r.telefone());
                selecionar(preposto, r.cpfPreposto());
            }
        });
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        atualizar();
    }

    private PessoaJuridicaDTO lerFormulario(String chave) {
        return new PessoaJuridicaDTO(chave, nome.getText(), email.getText(), telefone.getText(),
                chave(preposto), null);
    }

    private void atualizar() {
        registros = controller.listar();
        preencher(tabela, registros, r -> new Object[] { r.cnpj(), r.nome(), r.email(), r.telefone(), r.preposto() });
        limpar();
    }

    private void limpar() {
        tabela.clearSelection();
        nome.setText("");
        email.setText("");
        telefone.setText("");
        cnpj.setText("");
        cnpj.setEditable(true);
        preposto.setSelectedIndex(-1);
    }
}

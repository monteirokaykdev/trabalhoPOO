package view;

import dto.ProcessoResumoDTO;
import dto.ProcessoDTO;
import java.util.List;

import java.awt.BorderLayout;
import java.awt.Frame;

import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import control.ProcessoController;
import dto.ItemDTO;

public class ProcessoView extends BaseView {
    private static final long serialVersionUID = 1L;

    private final JTextField numero = campo("Número:", new JTextField());
    private final JTextField abertura = campo("Data de abertura (dd/mm/aaaa):", new JTextField());
    private final JComboBox<ItemDTO> tribunal = campo("Tribunal:", new JComboBox<>());
    private final JComboBox<ItemDTO> cliente = campo("Cliente:", new JComboBox<>());
    private final JComboBox<ItemDTO> parte = campo("Parte contrária:", new JComboBox<>());
    private final JComboBox<String> fase = campo("Fase (para alterar):", new JComboBox<>());
    private final JTable tabela = tabela("Número", "Abertura", "Tribunal", "Cliente", "Parte contrária", "Fase",
            "Situação", "Total de custas");
    private final transient ProcessoController controller;

    private transient List<ProcessoResumoDTO> registros;

    public ProcessoView(Frame dona, ProcessoController controller) {
        super(dona, "Processos");
        tabela.getColumnModel().getColumn(0).setPreferredWidth(190);
        this.controller = controller;
        preencher(tribunal, controller.opcoesTribunal());
        preencher(cliente, controller.opcoesPessoa());
        preencher(parte, controller.opcoesPessoa());
        controller.fases().forEach(fase::addItem);

        botao("Cadastrar", () -> {
            controller.cadastrar(new ProcessoDTO(numero.getText(), abertura.getText(), chave(tribunal),
                    chave(cliente), chave(parte)));
            numero.setText("");
            abertura.setText("");
            atualizar();
        });
        botao("Alterar fase", () -> {
            controller.alterarFase(selecionado(tabela), (String) fase.getSelectedItem());
            atualizar();
        });
        botao("Concluir / Reabrir", () -> {
            controller.alternarConclusao(selecionado(tabela));
            atualizar();
        });
        botao("Excluir", () -> {
            String chave = selecionado(tabela);
            if (confirmar("Excluir o processo, suas audiências e despesas?")) {
                controller.excluir(chave);
                atualizar();
            }
        });
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int i = tabela.getSelectedRow();
            if (i >= 0) {
                fase.setSelectedItem(registros.get(i).fase());
            }
        });
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        atualizar();
    }

    private void atualizar() {
        registros = controller.listar();
        preencher(tabela, registros, r -> new Object[] { r.numero(), r.dataAbertura(), r.tribunal(), r.cliente(), r.parteContraria(), r.fase(),
                r.situacao(), r.totalCustas() });
    }
}

package com.raven.form;

import dao.PacienteDAO;
import java.awt.Component;
import javax.swing.AbstractCellEditor;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;

public class TableActionCellEditorPaciente extends AbstractCellEditor implements TableCellEditor {

    private final Panel_Action panel;
    private final TableActionEvent event;

    public TableActionCellEditorPaciente(JTable table) {

        this.event = new TableActionEvent() {

            @Override
            public void onEdit(int row) {
                int id = Integer.parseInt(table.getValueAt(row, 0).toString());
                new FormEditarPaciente(id).setVisible(true);
            }

            @Override
            public void onView(int row) {
                int id = Integer.parseInt(table.getValueAt(row, 0).toString());
                new FormVerPaciente(id).setVisible(true);
            }

            @Override
            public void onDelete(int row) {

                int id = Integer.parseInt(table.getValueAt(row, 0).toString());

                int opcao = JOptionPane.showConfirmDialog(
                        table,
                        "Deseja realmente excluir este paciente?",
                        "Confirmação",
                        JOptionPane.YES_NO_OPTION
                );

                if (opcao == JOptionPane.YES_OPTION) {

                    // DELETA NO BANCO
                    PacienteDAO dao = new PacienteDAO();
                    dao.deletar(id);

                    // REMOVE DA TABELA
                    DefaultTableModel model =
                            (DefaultTableModel) table.getModel();
                    model.removeRow(row);
                }
            }
        };

        panel = new Panel_Action();

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                panel.initEvent(event, row);
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value,
            boolean isSelected, int row, int column) {

        panel.initEvent(event, row);
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return panel;
    }
}

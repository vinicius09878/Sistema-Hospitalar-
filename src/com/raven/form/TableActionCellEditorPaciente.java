package com.raven.form;

import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import javax.swing.AbstractCellEditor;

public class TableActionCellEditorPaciente extends AbstractCellEditor implements TableCellEditor {

    private final Panel_Action panel;
    private final TableActionEvent event;

    public TableActionCellEditorPaciente(JTable table) {

        // Implementação REAL das ações do paciente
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
                new FormAgendarConsulta(id).setVisible(true);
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
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {

        panel.initEvent(event, row);
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return panel;
    }
}
    
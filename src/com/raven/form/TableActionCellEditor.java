package com.raven.form;

import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import javax.swing.AbstractCellEditor;
import javax.swing.table.DefaultTableModel;
import utils.Conexao;

public class TableActionCellEditor extends AbstractCellEditor implements TableCellEditor {

    private final Panel_Action panel;
    private final TableActionEvent event;

    public TableActionCellEditor(JTable table, TableActionEvent event) {

        this.event = event;
        this.panel = new Panel_Action();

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

package com.raven.form;

import dao.RecepcionistaDAO;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.AbstractCellEditor;

/**
 * Editor de célula para a coluna Action da tabela de Recepcionistas.
 * Usa Panel_Action e TableActionEvent para executar editar/ver/excluir.
 */
public class TableActionCellEditorRecep extends AbstractCellEditor implements TableCellEditor {

    private final Panel_Action panel;
    private final TableActionEvent event;

    public TableActionCellEditorRecep(JTable table) {
        this.panel = new Panel_Action();

        // Evento implementado usando a tabela fornecida (capturada)
        this.event = new TableActionEvent() {
            @Override
            public void onEdit(int row) {
                if (row < 0) return;
                try {
                    int id = Integer.parseInt(table.getValueAt(row, 0).toString());
                    // Abre o formulário de edição com callback para atualizar linha
                    FormEditarRecepcionista editarForm = new FormEditarRecepcionista(id);
                    editarForm.setOnSaveCallback(() -> {
                        try {
                            RecepcionistaDAO dao = new RecepcionistaDAO();
                            var r = dao.buscarPorId(id);
                            if (r != null) {
                                DefaultTableModel model = (DefaultTableModel) table.getModel();
                                model.setValueAt(r.getNome(), row, 1);
                                model.setValueAt(r.getEmail(), row, 2);
                                model.setValueAt(r.getCpf(), row, 3);
                                model.setValueAt(r.getTelefone(), row, 4);
                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    });
                    editarForm.setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            @Override
            public void onView(int row) {
                if (row < 0) return;
                try {
                    int id = Integer.parseInt(table.getValueAt(row, 0).toString());
                    new FormVerRecepcionista(id).setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            @Override
            public void onDelete(int row) {
                if (row < 0) return;
                try {
                    int id = Integer.parseInt(table.getValueAt(row, 0).toString());
                    RecepcionistaDAO dao = new RecepcionistaDAO();
                    boolean ok = dao.deletar(id);
                    if (ok) {
                        DefaultTableModel model = (DefaultTableModel) table.getModel();
                        model.removeRow(row);
                        System.out.println("Recepcionista deletado com sucesso!");
                    } else {
                        System.out.println("Falha ao deletar recepcionista (não encontrado).");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        };

        // inicializa o painel com evento (linha será atualizada no getTableCellEditorComponent)
        panel.initEvent(event, -1);
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {

        // atualiza a linha no painel para que os botões usem a linha correta
        panel.initEvent(event, row);
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return null;
    }
}

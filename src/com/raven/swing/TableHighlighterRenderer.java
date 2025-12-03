package com.raven.swing;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

public class TableHighlighterRenderer extends DefaultTableCellRenderer {

    private String search = "";

    public void setSearch(String search) {
        this.search = search.toLowerCase();
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {

        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);

        if (search.isEmpty() || value == null) {
            return c; // sem pesquisa → texto normal
        }

        String cellText = value.toString().toLowerCase();

        if (cellText.contains(search)) {
            c.setBackground(new Color(255, 255, 150)); // amarelo claro
        } else {
            c.setBackground(Color.WHITE);
        }

        if (isSelected) {
            c.setBackground(new Color(184, 207, 229)); // cor padrão de seleção
        }

        return c;
    }
}

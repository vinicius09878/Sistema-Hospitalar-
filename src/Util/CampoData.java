package utils;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.event.HierarchyEvent;
import java.awt.event.HierarchyListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class CampoData extends JFormattedTextField {


private static final long serialVersionUID = 1L;
private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

public CampoData() {
    super();

    try {
        MaskFormatter mask = new MaskFormatter("##/##/####") {
            private static final long serialVersionUID = 1L;

            // Evita o beep ao digitar algo inválido
            @Override
            protected void invalidEdit() {
                // não faz nada
            }
        };
        mask.setPlaceholderCharacter('_');
        mask.setValidCharacters("0123456789");
        mask.setAllowsInvalid(false);
        mask.install(this);

        setColumns(10);
        setFocusLostBehavior(JFormattedTextField.PERSIST);
        setText("__/__/____");

        // Coloca caret no início ao ganhar foco
        this.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                SwingUtilities.invokeLater(() -> setCaretPosition(0));
            }
        });

        // Coloca caret no início quando o componente for exibido pela primeira vez
        this.addHierarchyListener(new HierarchyListener() {
            @Override
            public void hierarchyChanged(HierarchyEvent e) {
                if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && isShowing()) {
                    SwingUtilities.invokeLater(() -> setCaretPosition(0));
                }
            }
        });

    } catch (Exception e) {
        System.err.println("Erro em CampoData: " + e.getMessage());
        e.printStackTrace();
    }
}

public String getDataTexto() {
    return this.getText();
}

public LocalDate getData() {
    String texto = getText();
    if (texto == null || texto.contains("_") || texto.trim().length() != 10) return null;

    try {
        return LocalDate.parse(texto, formatter);
    } catch (DateTimeParseException ex) {
        return null;
    }
}

public boolean dataValida() {
    LocalDate d = getData();
    return d != null && !d.isAfter(LocalDate.now());
}

public boolean idadeMinima(int anos) {
    LocalDate d = getData();
    return d != null && !d.plusYears(anos).isAfter(LocalDate.now());
}

    public void limpar() {
      setText("__/__/____");
    SwingUtilities.invokeLater(() -> setCaretPosition(0));
    }

   
}

package utils;

import javax.swing.*;
import javax.swing.text.MaskFormatter;

/** Campo formatado para CRM (6 dígitos + '-' + 2 letras) */
public class CampoCRM extends JFormattedTextField {

public CampoCRM() {
    super();
    try {
        // Máscara para CRM: 6 dígitos + '-' + 2 letras
        MaskFormatter mask = new MaskFormatter("######-UU");
        mask.setPlaceholderCharacter('_');
        mask.setAllowsInvalid(false);
        mask.setValidCharacters("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz");
        mask.install(this);

        // Cursor sempre no início ao ganhar foco
        this.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                SwingUtilities.invokeLater(() -> setCaretPosition(0));
            }
        });

    } catch (Exception e) {
        System.err.println("Erro em CampoCRM: " + e.getMessage());
        e.printStackTrace();
    }
}

/** Retorna o CRM sem underscores */
public String getCRM() {
    return this.getText().replace("_", "");
}

/** Verifica se o CRM tem o formato correto: 6 dígitos + '-' + 2 letras */
public boolean crmValido() {
    return getCRM().matches("\\d{6}-[A-Za-z]{2}");
}

    public String getChave() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

  
}
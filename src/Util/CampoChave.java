package utils;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.HashMap;
import java.util.Map;

public class CampoChave extends JFormattedTextField {

    private static final long serialVersionUID = 1L;

    private static final Map<String, String> numerosPredefinidos = new HashMap<>();
    static {
        numerosPredefinidos.put("ADM", "1234");
        numerosPredefinidos.put("REC", "4321");
        numerosPredefinidos.put("FIN", "9012");
    }

    public CampoChave() {
        super();
        initMask();
    }

    private void initMask() {
        try {
            MaskFormatter mask = new MaskFormatter("UUU-####") {
                private static final long serialVersionUID = 1L;

                @Override
                protected void invalidEdit() {
                    // não faz nada, evita beep
                }
            };
            mask.setPlaceholderCharacter('_');
            mask.setValidCharacters("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
            mask.setAllowsInvalid(false);
            mask.install(this);

            setText("___-____"); // guia visual

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    SwingUtilities.invokeLater(() -> {
                        String txt = getText();
                        int pos = txt.indexOf('_'); // vai pro primeiro underscore
                        if (pos >= 0) setCaretPosition(pos);
                        else setCaretPosition(0);
                    });
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getChave() {
        return getText().replace("_", "").toUpperCase();
    }

    public boolean chaveValida() {
        String chave = getChave();
        if (!chave.matches("[A-Z]{3}-\\d{4}")) return false;
        String sigla = chave.substring(0, 3);
        return numerosPredefinidos.containsKey(sigla);
    }

    public void aplicarNumeroPredefinido() {
        String chave = getChave();
        if (chave.length() < 3) return;
        String sigla = chave.substring(0, 3);
        String numero = numerosPredefinidos.get(sigla);
        if (numero != null) {
            setText(sigla + "-" + numero);
        }
    }
}

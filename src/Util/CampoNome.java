package utils;

import javax.swing.JTextField;

public class CampoNome extends JTextField {

    public CampoNome() {
        super();
        try {
            this.addKeyListener(new java.awt.event.KeyAdapter() {
                public void keyTyped(java.awt.event.KeyEvent evt) {
                    char c = evt.getKeyChar();
                    if (!Character.isLetter(c) && c != ' ' && c != 'ç' && c != 'Ç') {
                        evt.consume();
                    }
                }
            });
        } catch (Exception e) {
            System.err.println("Erro em CampoNome: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
package utils;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

public class CampoCPFCompleto extends JFormattedTextField {

    public CampoCPFCompleto() {
        super();
        try {
            // Cria e configura a máscara para CPF (###.###.###-##)
            MaskFormatter mask = new MaskFormatter("###.###.###-##");
            mask.setPlaceholderCharacter('_');
            mask.setAllowsInvalid(false);
            mask.install(this);

            // Garante que ao clicar o cursor vá ao início
            this.addFocusListener(new java.awt.event.FocusAdapter() {
                public void focusGained(java.awt.event.FocusEvent evt) {
                    SwingUtilities.invokeLater(() -> setCaretPosition(0));
                }
            });

        } catch (Exception e) {
            // Captura e imprime erros (ex.: problemas com MaskFormatter)
            System.err.println("Erro em CampoCPFCompleto: " + e.getMessage());
            e.printStackTrace();
            // Não lança a exceção para evitar crash do formulário
        }
    }

    /** Retorna o CPF sem máscara (pontos, traços e underscores removidos) */
    public String getCPF() {
        return this.getText().replace(".", "").replace("-", "").replace("_", "");
    }

    /** Verifica se o CPF é válido usando a classe Validacao */
    public boolean cpfValido() {
        String cpf = getCPF();
        return utils.Validacao.cpfValido(cpf);
    }
}
package utils;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;

public class CampoTelefone extends JFormattedTextField {

    public CampoTelefone() {
        super(criarMascara());
        setColumns(16);
    }

    private static MaskFormatter criarMascara() {
        try {
            MaskFormatter mask = new MaskFormatter("(##) #####-####");
            mask.setPlaceholderCharacter('_');
            mask.setAllowsInvalid(false);
            mask.setOverwriteMode(true);
            return mask;
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Retorna o telefone apenas com números */
    public String getTelefoneLimpo() {
        return getText().replaceAll("[()\\-\\s_]", "");
    }

    /** Método padrão de validação */
    public boolean telefoneValido() {
        return getTelefoneLimpo().matches("\\d{11}");
    }

    /* ---------------------------------------------------
       MÉTODOS EXTRAS PARA COMPATIBILIDADE COM Panel_Med
       --------------------------------------------------- */

    // Caso o painel espere este nome:
    public boolean isTelefoneValido() {
        return telefoneValido();
    }

    // Caso espere outro nome comum:
    public boolean validarTelefone() {
        return telefoneValido();
    }

    // Caso use estilo inglês:
    public boolean isValidPhone() {
        return telefoneValido();
    }

    // Caso esteja chamando assim:
    public boolean phoneValido() {
        return telefoneValido();
    }
}

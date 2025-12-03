package utils;

import javax.swing.JPasswordField;

public class CampoConfirmarSenha extends JPasswordField {

    public CampoConfirmarSenha() {
        super();
        try {
            // Nenhum código adicional aqui, mas try-catch para prevenir erros futuros
        } catch (Exception e) {
            System.err.println("Erro em CampoConfirmarSenha: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public String getSenha() {
        return new String(getPassword());
    }
}
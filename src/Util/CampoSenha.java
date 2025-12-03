package utils;

import javax.swing.JPasswordField;

public class CampoSenha extends JPasswordField {

    public CampoSenha() {
        super();
        try {
            // Nenhum código adicional aqui, mas try-catch para prevenir erros futuros
        } catch (Exception e) {
            System.err.println("Erro em CampoSenha: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public String getSenha() {
        return new String(getPassword());
    }
}
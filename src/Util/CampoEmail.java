package utils;

import javax.swing.JTextField;

public class CampoEmail extends JTextField {

    public CampoEmail() {
        super();
        try {
            // Nenhum código adicional aqui, mas try-catch para prevenir erros futuros
        } catch (Exception e) {
            System.err.println("Erro em CampoEmail: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public boolean emailValido() {
        return Validacao.emailValido(getText());
    }
}
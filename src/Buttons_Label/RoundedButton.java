package Buttons_Label;

import java.awt.*;
import java.beans.BeanProperty;
import javax.swing.JButton;

public class RoundedButton extends JButton {

    // 🎨 Cores do botão
    private final Color backgroundColor = new Color(255, 255, 255);  // Fundo branco
    private final Color borderColor = new Color(180, 180, 180);     // Borda sutil cinza

    public RoundedButton() {
        setText("Botão");                        // Texto padrão
        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(new Color(0, 0, 102));     // Azul escuro para contraste
        setContentAreaFilled(false);             // Remove fundo padrão
        setFocusPainted(false);                  // Remove efeito de foco
        setBorderPainted(false);                 // Remove borda padrão
        setCursor(new Cursor(Cursor.HAND_CURSOR)); // Cursor tipo mãozinha
    }

    // Propriedades JavaBean para o designer visual
    @BeanProperty(description = "Texto exibido no botão")
    @Override
    public String getText() {
        return super.getText();
    }

    @BeanProperty(description = "Fonte do texto do botão")
    @Override
    public Font getFont() {
        return super.getFont();
    }

    @BeanProperty(description = "Cor do texto do botão")
    @Override
    public Color getForeground() {
        return super.getForeground();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fundo arredondado branco
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

        // Borda leve cinza
        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

        // Texto
        super.paintComponent(g);
    }
}

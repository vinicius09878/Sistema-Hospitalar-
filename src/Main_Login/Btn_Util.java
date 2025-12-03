package Main_Login;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.Timer;

public class Btn_Util extends JButton {
    private boolean isPressed = false;
    private boolean isHovered = false;
    private float scale = 1.0f;
    private Timer animationTimer;
    private Color borderColor = new Color(180, 180, 180);
    private Color pressedBorderColor = new Color(120, 120, 120);
    private Color shadowColor = new Color(0, 0, 0, 80); // Cor da sombra com transparência
    private int shadowOffset = 3; // Deslocamento da sombra

    public Btn_Util() {
        setText("Salvar");
        setFont(new Font("Dialog", Font.BOLD, 14));
        setForeground(Color.BLACK);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        setupAnimation();
        setupMouseListeners();
    }

    private void setupAnimation() {
        animationTimer = new Timer(10, e -> {
            if (isPressed) {
                // Animação de pressionar (encolher)
                if (scale > 0.95f) {
                    scale -= 0.05f;
                    repaint();
                } else {
                    animationTimer.stop();
                }
            } else {
                // Animação de soltar (voltar ao normal)
                if (scale < 1.0f) {
                    scale += 0.05f;
                    repaint();
                } else {
                    animationTimer.stop();
                }
            }
        });
    }

    private void setupMouseListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                isPressed = true;
                animationTimer.start();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
                animationTimer.start();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                // Se o mouse sair enquanto pressionado, volta ao normal
                if (isPressed) {
                    isPressed = false;
                    animationTimer.start();
                }
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        int width = getWidth();
        int height = getHeight();
        
        // Calcula o novo tamanho baseado na escala
        int newWidth = (int)(width * scale);
        int newHeight = (int)(height * scale);
        
        // Calcula a posição para centralizar o botão durante a animação
        int x = (width - newWidth) / 2;
        int y = (height - newHeight) / 2;

        // Desenha a sombra apenas quando hovered ou pressed
        if (isHovered || isPressed) {
            drawShadow(g2, x, y, newWidth, newHeight);
        }

        // Fundo branco com animação de escala
        g2.setColor(Color.WHITE);
        g2.fillRect(x, y, newWidth, newHeight);

        // Desenha a borda
        g2.setColor(isPressed ? pressedBorderColor : borderColor);
        g2.setStroke(new BasicStroke(2.0f));
        g2.drawRect(x, y, newWidth, newHeight);

        // Desenha o texto centralizado considerando a escala
        FontMetrics fm = g2.getFontMetrics();
        Rectangle stringBounds = fm.getStringBounds(getText(), g2).getBounds();
        int textX = (width - stringBounds.width) / 2;
        int textY = (height - stringBounds.height) / 2 + fm.getAscent();
        
        g2.setColor(getForeground());
        g2.drawString(getText(), textX, textY);
    }

    private void drawShadow(Graphics2D g2, int x, int y, int width, int height) {
        // Cria um gradiente para a sombra (mais intensa na base)
        GradientPaint shadowGradient = new GradientPaint(
            x, y, new Color(shadowColor.getRed(), shadowColor.getGreen(), shadowColor.getBlue(), 30),
            x, y + height, new Color(shadowColor.getRed(), shadowColor.getGreen(), shadowColor.getBlue(), 80)
        );
        
        g2.setPaint(shadowGradient);
        
        // Desenha múltiplas camadas para criar um efeito de sombra suave
        for (int i = 1; i <= shadowOffset; i++) {
            g2.fillRect(x + i, y + i, width, height);
        }
        
        // Sombra adicional mais suave para o efeito de hover
        if (isHovered && !isPressed) {
            g2.setColor(new Color(shadowColor.getRed(), shadowColor.getGreen(), shadowColor.getBlue(), 20));
            g2.fillRect(x + shadowOffset + 1, y + shadowOffset + 1, width, height);
        }
    }

    // Métodos para customizar a sombra
    public void setShadowColor(Color color) {
        this.shadowColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), 80);
        repaint();
    }

    public void setShadowOffset(int offset) {
        this.shadowOffset = Math.max(1, Math.min(offset, 8)); // Limita entre 1 e 8
        repaint();
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
        repaint();
    }

    public void setPressedBorderColor(Color color) {
        this.pressedBorderColor = color;
        repaint();
    }

    // Métodos para obter as configurações
    public Color getShadowColor() {
        return shadowColor;
    }

    public int getShadowOffset() {
        return shadowOffset;
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public Color getPressedBorderColor() {
        return pressedBorderColor;
    }

    // Método para verificar se está com hover
    public boolean isHovered() {
        return isHovered;
    }

    // Método para verificar se está pressionado
    public boolean isPressed() {
        return isPressed;
    }
}
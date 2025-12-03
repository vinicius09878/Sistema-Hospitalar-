package Buttons_Label;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.Timer;

public class ModernButton extends JButton {

    private float scale = 1f;
    private float shadow = 6f;
    private boolean hovering = false;
    private boolean pressing = false;

    private Timer animation;

    public ModernButton() {
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setForeground(Color.BLACK);
        setFont(new Font("Dialog", Font.BOLD, 14));

        animation = new Timer(8, e -> animate());

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovering = true;
                animation.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovering = false;
                pressing = false;
                animation.start();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                pressing = true;
                animation.start();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                pressing = false;
                animation.start();
            }
        });
    }

    private void animate() {
        float targetScale = pressing ? 0.94f : (hovering ? 1.03f : 1f);
        float targetShadow = hovering ? 12f : 6f;

        scale += (targetScale - scale) * 0.2f;
        shadow += (targetShadow - shadow) * 0.2f;

        repaint();

        if (Math.abs(scale - targetScale) < 0.01f)
            animation.stop();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Centro da animação
        int newW = (int) (w * scale);
        int newH = (int) (h * scale);
        int x = (w - newW) / 2;
        int y = (h - newH) / 2;

        // Sombra suave
        g2.setColor(new Color(0, 0, 0, 70));
        g2.fillRoundRect(x, (int) (y + shadow / 2), newW, newH, 18, 18);

        // Botão
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(x, y, newW, newH, 18, 18);

        // Borda
        g2.setColor(new Color(180, 180, 180));
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(x, y, newW, newH, 18, 18);

        // Texto
        g2.setColor(getForeground());
        FontMetrics fm = g2.getFontMetrics();
        int textX = w / 2 - fm.stringWidth(getText()) / 2;
        int textY = h / 2 + fm.getAscent() / 2 - 2;
        g2.drawString(getText(), textX, textY);

        g2.dispose();
    }
}

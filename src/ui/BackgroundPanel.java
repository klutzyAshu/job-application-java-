package ui;

import util.Theme;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {

    public BackgroundPanel() {
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        int w = getWidth();
        int h = getHeight();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setPaint(new GradientPaint(
                0, 0, Theme.background(),
                w, h, Theme.background2()));
        g2.fillRect(0, 0, w, h);

        g2.setColor(new Color(37, 99, 235, Theme.dark ? 45 : 25));
        g2.fillOval(-180, -180, 500, 500);

        g2.setColor(new Color(59, 130, 246, Theme.dark ? 30 : 18));
        g2.fillOval(w - 320, h - 320, 500, 500);

        g2.setColor(new Color(255, 255, 255, Theme.dark ? 5 : 25));
        g2.fillOval(w - 150, 90, 100, 100);
        g2.fillOval(80, h - 160, 70, 70);

        g2.dispose();
    }
}

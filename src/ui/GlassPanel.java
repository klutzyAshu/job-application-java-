package ui;

import util.Theme;

import javax.swing.*;
import java.awt.*;

public class GlassPanel extends JPanel {

    private final int radius;

    public GlassPanel() {
        this(28);
    }

    public GlassPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
        setBorder(BorderFactory.createLineBorder(
                new Color(255, 255, 255, 35)));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Theme.card());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(),
                radius, radius);

        g2.setColor(new Color(255, 255, 255, Theme.dark ? 12 : 80));
        g2.fillRoundRect(1, 1, getWidth() - 2,
                Math.max(20, getHeight() / 3), radius, radius);

        g2.dispose();
        super.paintComponent(g);
    }
}

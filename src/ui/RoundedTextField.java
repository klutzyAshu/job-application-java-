package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RoundedTextField extends JTextField {

    private int radius = 15;

    public RoundedTextField() {
        super();

        setOpaque(false);

        setBorder(
                new EmptyBorder(
                        0, 15, 0, 15
                )
        );

        setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14
                )
        );
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Background
        g2.setColor(
                new Color(30, 41, 59)
        );

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                radius,
                radius
        );

        // Border
        g2.setColor(
                new Color(71, 85, 105)
        );

        g2.drawRoundRect(
                0,
                0,
                getWidth() - 1,
                getHeight() - 1,
                radius,
                radius
        );

        g2.dispose();

        super.paintComponent(g);
    }
}
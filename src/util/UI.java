package util;

import ui.BackgroundPanel;
import ui.GlassPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class UI {

    private UI() {
    }

    public static BackgroundPanel background() {
        BackgroundPanel panel = new BackgroundPanel();
        panel.setLayout(new BorderLayout());
        return panel;
    }

    public static JPanel topBar(Runnable themeAction) {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.setBorder(new EmptyBorder(18, 28, 0, 28));

        JLabel logo = new JLabel("getHired");
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(Theme.BLUE);
        bar.add(logo, BorderLayout.WEST);

        JButton theme = new JButton(Theme.dark ? "☀  Light" : "☾  Dark");
        styleTheme(theme);
        theme.addActionListener(e -> themeAction.run());
        bar.add(theme, BorderLayout.EAST);

        return bar;
    }

    private static void styleTheme(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(Theme.text());
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.line()),
                new EmptyBorder(7, 13, 7, 13)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static JButton themeButton(Runnable action) {
        JButton button = new JButton(Theme.dark ? "☀  Light" : "☾  Dark");
        styleTheme(button);
        button.addActionListener(e -> action.run());
        return button;
    }

    public static JLabel title(String text, int size) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, size));
        label.setForeground(Theme.text());
        return label;
    }

    public static JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(Theme.text());
        return label;
    }

    public static JLabel muted(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setForeground(Theme.muted());
        return label;
    }

    public static JTextField field(String hint) {
        JTextField field = new JTextField();
        styleField(field);
        field.setToolTipText(hint);
        return field;
    }

    public static JPasswordField password(String hint) {
        JPasswordField field = new JPasswordField();
        styleField(field);
        field.setToolTipText(hint);
        return field;
    }

    private static void styleField(JTextField field) {
        field.setPreferredSize(new Dimension(330, 40));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setForeground(Theme.text());
        field.setCaretColor(Theme.BLUE);
        field.setBackground(Theme.input());
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.line()),
                new EmptyBorder(0, 12, 0, 12)));
    }

    public static void styleCombo(JComboBox<?> box) {
        box.setPreferredSize(new Dimension(330, 40));
        box.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        box.setFont(new Font("SansSerif", Font.PLAIN, 13));
        box.setForeground(Theme.text());
        box.setBackground(Theme.input());
        box.setFocusable(false);
    }

    public static JButton primary(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(330, 44));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(Theme.BLUE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 18, 8, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(Theme.BLUE_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(Theme.BLUE);
            }
        });
        return button;
    }

    public static JButton secondary(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(330, 42));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(Theme.BLUE);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createLineBorder(Theme.BLUE));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static GlassPanel card() {
        return new GlassPanel();
    }

    public static void refresh(JFrame frame) {
        frame.repaint();
        frame.revalidate();
    }

    public static void applyTheme(Container root) {
        applyTheme(root, root);
    }

    private static void applyTheme(Component component, Component root) {
        if (component instanceof JLabel) {
            ((JLabel) component).setForeground(Theme.text());
        }

        if (component instanceof JTextField) {
            JTextField field = (JTextField) component;
            field.setForeground(Theme.text());
            field.setBackground(Theme.input());
            field.setCaretColor(Theme.BLUE);
        }

        if (component instanceof JComboBox) {
            JComboBox<?> box = (JComboBox<?>) component;
            box.setForeground(Theme.text());
            box.setBackground(Theme.input());
        }

        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                applyTheme(child, root);
            }
        }

        if (component == root) {
            root.setBackground(Theme.background());
        }
    }

    public static void addFooter(JPanel root, String text) {
        JLabel footer = muted(text);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(0, 0, 14, 0));
        root.add(footer, BorderLayout.SOUTH);
    }
}

package ui;

import dao.UserDAO;
import model.User;
import util.Theme;
import util.UI;
import util.Utils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JButton themeButton;

    public LoginPage() {
        setTitle("getHired - Login");
        setSize(1050, 680);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        build();
        setVisible(true);
    }

    private void build() {
        BackgroundPanel root = UI.background();
        setContentPane(root);

        root.add(createTopBar(), BorderLayout.NORTH);
        root.add(createCard(), BorderLayout.CENTER);
        UI.addFooter(root, "© 2026 getHired • Find your next opportunity");
        updateTheme();
    }

    private JPanel createTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.setBorder(new EmptyBorder(18, 28, 0, 28));

        JLabel logo = UI.title("getHired", 20);
        logo.setForeground(Theme.BLUE);
        bar.add(logo, BorderLayout.WEST);

        themeButton = UI.themeButton(this::toggleTheme);
        bar.add(themeButton, BorderLayout.EAST);
        return bar;
    }

    private JPanel createCard() {
        GlassPanel card = UI.card();
        card.setPreferredSize(new Dimension(850, 500));
        card.setLayout(new GridLayout(1, 2));

        card.add(createWelcome());
        card.add(createForm());
        return wrap(card);
    }

    private JPanel wrap(Component component) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.add(component);
        return panel;
    }

    private JPanel createWelcome() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(45, 45, 45, 25));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel("💼");
        icon.setFont(new Font("SansSerif", Font.PLAIN, 52));

        JLabel title = UI.title("<html>Build Your<br>Career.</html>", 38);
        title.setForeground(Theme.BLUE);

        JLabel text = UI.muted("<html>Find opportunities, connect with employers,<br>"
                + "and take the next step in your career.</html>");
        text.setBorder(new EmptyBorder(18, 0, 28, 0));

        panel.add(icon);
        panel.add(Box.createVerticalStrut(12));
        panel.add(title);
        panel.add(text);
        panel.add(UI.muted("✓  Find suitable jobs"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(UI.muted("✓  Connect with employers"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(UI.muted("✓  Manage applications"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(UI.muted("✓  Build your career"));

        return panel;
    }

    private JPanel createForm() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setOpaque(false);
        outer.setBorder(new EmptyBorder(35, 40, 35, 40));

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        form.add(UI.title("Welcome Back", 28));
        form.add(Box.createVerticalStrut(5));
        form.add(UI.muted("Login to continue to your account"));
        form.add(Box.createVerticalStrut(24));

        form.add(UI.label("Email / Username"));
        usernameField = UI.field("Enter your email");
        addField(form, usernameField);

        form.add(UI.label("Password"));
        passwordField = UI.password("Enter your password");
        addField(form, passwordField);

        form.add(UI.label("Login as"));
        roleBox = new JComboBox<>(new String[]{"employee", "employer"});
        UI.styleCombo(roleBox);
        addField(form, roleBox);

        loginButton(form);
        form.add(Box.createVerticalStrut(10));
        signupButton(form);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        outer.add(form, gbc);
        return outer;
    }

    private void addField(JPanel form, JComponent field) {
        form.add(Box.createVerticalStrut(6));
        form.add(field);
        form.add(Box.createVerticalStrut(13));
    }

    private void loginButton(JPanel form) {
        JButton button = UI.primary("Login");
        button.addActionListener(e -> login());
        form.add(button);
    }

    private void signupButton(JPanel form) {
        JButton button = UI.secondary("Create New Account");
        button.addActionListener(e -> new SignupPage());
        form.add(button);
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (Utils.isEmpty(username) || Utils.isEmpty(password)) {
            warn("Please fill in all fields.");
            return;
        }

        User user = new UserDAO().login(username, password);
        if (user == null) {
            error("Invalid username or password.");
            return;
        }

        dispose();
        if ("employer".equals(user.getRole())) {
            new EmployerDashboard(user);
        } else {
            new EmployeeDashboard(user);
        }
    }

    private void toggleTheme() {
        Theme.dark = !Theme.dark;
        updateTheme();
    }

    private void updateTheme() {
        UI.applyTheme(getContentPane());
        themeButton.setText(Theme.dark ? "☀  Light" : "☾  Dark");
        themeButton.setForeground(Theme.text());
        UI.refresh(this);
    }

    private void warn(String message) {
        JOptionPane.showMessageDialog(this, message, "Check Details",
                JOptionPane.WARNING_MESSAGE);
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Login Failed",
                JOptionPane.ERROR_MESSAGE);
    }
}

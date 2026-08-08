package ui;

import dao.UserDAO;
import model.User;
import util.Theme;
import util.UI;
import util.Utils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SignupPage extends JFrame {

    private JTextField usernameField;
    private JTextField fullNameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JButton themeButton;

    public SignupPage() {
        setTitle("getHired - Create Account");
        setSize(1050, 720);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        build();
        setVisible(true);
    }

    private void build() {
        BackgroundPanel root = UI.background();
        setContentPane(root);

        root.add(createTopBar(), BorderLayout.NORTH);
        root.add(createCard(), BorderLayout.CENTER);
        UI.addFooter(root, "© 2026 getHired • Start your career journey");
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
        card.setPreferredSize(new Dimension(860, 540));
        card.setLayout(new GridLayout(1, 2));

        card.add(createWelcome());
        card.add(createForm());

        JPanel wrap = new JPanel(new GridBagLayout());
        wrap.setOpaque(false);
        wrap.add(card);
        return wrap;
    }

    private JPanel createWelcome() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(45, 45, 45, 25));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel("🚀");
        icon.setFont(new Font("SansSerif", Font.PLAIN, 50));

        JLabel title = UI.title("<html>Start Your<br>Journey.</html>", 36);
        title.setForeground(Theme.BLUE);

        JLabel text = UI.muted("<html>Create your getHired account and discover<br>"
                + "new opportunities waiting for you.</html>");
        text.setBorder(new EmptyBorder(18, 0, 28, 0));

        panel.add(icon);
        panel.add(Box.createVerticalStrut(12));
        panel.add(title);
        panel.add(text);
        panel.add(UI.muted("✓  Create your professional profile"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(UI.muted("✓  Discover suitable opportunities"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(UI.muted("✓  Connect with employers"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(UI.muted("✓  Grow your career"));

        return panel;
    }

    private JPanel createForm() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setOpaque(false);
        outer.setBorder(new EmptyBorder(25, 35, 25, 40));

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        form.add(UI.title("Create Account", 27));
        form.add(Box.createVerticalStrut(4));
        form.add(UI.muted("Join getHired today"));
        form.add(Box.createVerticalStrut(15));

        usernameField = addText(form, "Username", "Enter username");
        fullNameField = addText(form, "Full Name", "Enter full name");
        emailField = addText(form, "Email Address", "Enter email");

        form.add(UI.label("Password"));
        passwordField = UI.password("Create a password");
        addField(form, passwordField);

        form.add(UI.label("Account Type"));
        roleBox = new JComboBox<>(new String[]{"employee", "employer"});
        UI.styleCombo(roleBox);
        addField(form, roleBox);

        JButton signup = UI.primary("Create Account");
        signup.addActionListener(e -> signup());
        form.add(signup);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        outer.add(form, gbc);
        return outer;
    }

    private JTextField addText(JPanel form, String label, String hint) {
        form.add(UI.label(label));
        JTextField field = UI.field(hint);
        addField(form, field);
        return field;
    }

    private void addField(JPanel form, JComponent field) {
        form.add(Box.createVerticalStrut(5));
        form.add(field);
        form.add(Box.createVerticalStrut(9));
    }

    private void signup() {
        String username = usernameField.getText().trim();
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String role = (String) roleBox.getSelectedItem();

        if (Utils.isEmpty(username) || Utils.isEmpty(fullName)
                || Utils.isEmpty(email) || Utils.isEmpty(password)) {
            warn("Please fill in all fields.");
            return;
        }

        if (!Utils.isValidEmail(username) || !Utils.isValidEmail(email)) {
            warn("Please enter valid email addresses.");
            return;
        }

        UserDAO dao = new UserDAO();
        if (dao.isUsernameTaken(username)) {
            warn("Username already exists.");
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        user.setFullName(fullName);
        user.setEmail(email);

        if (dao.registerUser(user)) {
            JOptionPane.showMessageDialog(this,
                    "Account created successfully!\nYou can now log in.",
                    "Welcome to getHired",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            error("Could not create the account.");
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
        JOptionPane.showMessageDialog(this, message, "Signup Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

package ui;

import dao.ApplicationDAO;
import dao.JobDAO;
import model.Application;
import model.Job;
import model.User;
import util.Theme;
import util.UI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class EmployeeDashboard extends JFrame {

    private final User employee;
    private JButton themeButton;
    private JPanel content;

    public EmployeeDashboard(User employee) {
        this.employee = employee;

        setTitle("getHired - Employee Dashboard");
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        build();
        setVisible(true);
    }

    private void build() {
        BackgroundPanel root = UI.background();
        setContentPane(root);

        root.add(createTopBar(), BorderLayout.NORTH);
        root.add(createMain(), BorderLayout.CENTER);
        UI.addFooter(root, "getHired • Employee workspace");
        updateTheme();
    }

    private JPanel createTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.setBorder(new EmptyBorder(18, 28, 0, 28));

        JLabel logo = UI.title("getHired", 20);
        logo.setForeground(Theme.BLUE);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        themeButton = UI.themeButton(this::toggleTheme);
        right.add(themeButton);

        JButton logout = UI.secondary("Logout");
        logout.setPreferredSize(new Dimension(90, 36));
        logout.addActionListener(e -> logout());
        right.add(logout);

        bar.add(logo, BorderLayout.WEST);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    private JPanel createMain() {
        content = new JPanel(new BorderLayout(20, 20));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(25, 45, 20, 45));

        GlassPanel welcome = UI.card();
        welcome.setLayout(new BorderLayout());
        welcome.setBorder(new EmptyBorder(28, 32, 28, 32));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        text.add(UI.title("Welcome, " + employee.getFullName(), 30));
        text.add(Box.createVerticalStrut(8));
        text.add(UI.muted("Find your next opportunity with getHired."));
        text.add(Box.createVerticalStrut(20));
        text.add(UI.muted("Choose an action below to continue."));

        welcome.add(text, BorderLayout.WEST);

        JPanel actions = new JPanel(new GridLayout(1, 2, 18, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(420, 120));

        JButton search = UI.primary("Search Jobs");
        search.addActionListener(e -> new SearchJobForm(employee));

        JButton applications = UI.secondary("My Applications");
        applications.addActionListener(e -> showApplications());

        actions.add(search);
        actions.add(applications);

        welcome.add(actions, BorderLayout.SOUTH);
        content.add(welcome, BorderLayout.CENTER);

        return content;
    }

    private void showApplications() {
        List<Application> apps =
                new ApplicationDAO().getApplicationsByEmployee(employee.getId());

        JDialog dialog = new JDialog(this, "My Applications", true);
        dialog.setSize(700, 450);
        dialog.setLocationRelativeTo(this);

        JPanel list = new JPanel();
        list.setBorder(new EmptyBorder(15, 15, 15, 15));
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        if (apps.isEmpty()) {
            list.add(UI.muted("You have not applied for any jobs yet."));
        } else {
            JobDAO jobs = new JobDAO();
            for (Application app : apps) {
                Job job = jobs.getJobById(app.getJobId());
                String title = job == null ? "Unknown job" : job.getTitle();

                GlassPanel row = UI.card();
                row.setLayout(new BorderLayout(10, 5));
                row.setBorder(new EmptyBorder(12, 16, 12, 16));

                row.add(UI.title(title, 15), BorderLayout.NORTH);
                row.add(UI.muted("Applied on: " + app.getDateApplied()),
                        BorderLayout.CENTER);
                list.add(row);
                list.add(Box.createVerticalStrut(10));
            }
        }

        dialog.add(new JScrollPane(list));
        dialog.setVisible(true);
    }

    private void logout() {
        dispose();
        new LoginPage();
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
}

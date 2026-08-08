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

public class EmployerDashboard extends JFrame {

    private final User employer;
    private JButton themeButton;

    public EmployerDashboard(User employer) {
        this.employer = employer;

        setTitle("getHired - Employer Dashboard");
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
        UI.addFooter(root, "getHired • Employer workspace");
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
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        GlassPanel card = UI.card();
        card.setPreferredSize(new Dimension(850, 430));
        card.setLayout(new BorderLayout(20, 20));
        card.setBorder(new EmptyBorder(35, 40, 35, 40));

        JPanel head = new JPanel();
        head.setOpaque(false);
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.add(UI.title("Welcome, " + employer.getFullName(), 30));
        head.add(Box.createVerticalStrut(8));
        head.add(UI.muted("Manage your job postings and applications."));

        card.add(head, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 20, 0));
        buttons.setOpaque(false);

        JButton post = UI.primary("Post a New Job");
        post.addActionListener(e -> new PostJobForm(employer));

        JButton applications = UI.secondary("View Applications");
        applications.addActionListener(e -> showApplications());

        buttons.add(post);
        buttons.add(applications);
        card.add(buttons, BorderLayout.CENTER);

        wrapper.add(card);
        return wrapper;
    }

    private void showApplications() {
        List<Job> jobs = new JobDAO().getJobsByEmployer(employer.getId());

        JDialog dialog = new JDialog(this, "Applications", true);
        dialog.setSize(750, 500);
        dialog.setLocationRelativeTo(this);

        JPanel list = new JPanel();
        list.setBorder(new EmptyBorder(15, 15, 15, 15));
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        if (jobs.isEmpty()) {
            list.add(UI.muted("You have not posted any jobs yet."));
        } else {
            ApplicationDAO dao = new ApplicationDAO();

            for (Job job : jobs) {
                List<Application> apps =
                        dao.getApplicationsByJob(job.getId());

                GlassPanel jobCard = UI.card();
                jobCard.setLayout(new BorderLayout(10, 8));
                jobCard.setBorder(new EmptyBorder(12, 16, 12, 16));

                jobCard.add(UI.title(job.getTitle(), 16),
                        BorderLayout.NORTH);

                String count = apps.size() + " application(s)";
                jobCard.add(UI.muted(count), BorderLayout.CENTER);

                list.add(jobCard);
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

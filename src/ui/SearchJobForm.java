package ui;

import dao.JobDAO;
import model.Job;
import model.User;
import util.Theme;
import util.UI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class SearchJobForm extends JFrame {

    private final User employee;
    private JTextField keywordField;
    private JTextField skillField;
    private JPanel resultsPanel;
    private JButton themeButton;

    public SearchJobForm(User employee) {
        this.employee = employee;

        setTitle("getHired - Find Jobs");
        setSize(900, 650);
        setMinimumSize(new Dimension(750, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        build();
        setVisible(true);
    }

    private void build() {
        BackgroundPanel root = UI.background();
        setContentPane(root);

        root.add(createTopBar(), BorderLayout.NORTH);
        root.add(createMain(), BorderLayout.CENTER);
        UI.addFooter(root, "getHired • Find your next opportunity");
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

    private JPanel createMain() {
        JPanel main = new JPanel(new BorderLayout(0, 15));
        main.setOpaque(false);
        main.setBorder(new EmptyBorder(20, 40, 15, 40));

        main.add(createFilters(), BorderLayout.NORTH);

        resultsPanel = new JPanel();
        resultsPanel.setOpaque(false);
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(resultsPanel);
        scroll.setBorder(null);
        scroll.getViewport().setOpaque(false);
        scroll.setOpaque(false);
        main.add(scroll, BorderLayout.CENTER);

        return main;
    }

    private JPanel createFilters() {
        GlassPanel card = UI.card();
        card.setBorder(new EmptyBorder(18, 20, 18, 20));

        JPanel row = new JPanel(new GridBagLayout());
        row.setOpaque(false);

        keywordField = UI.field("Search by job title");
        skillField = UI.field("Search by skill");

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(0, 0, 0, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        row.add(filter("Keyword", keywordField), g);
        row.add(filter("Skills", skillField), g);

        JButton search = UI.primary("Search");
        search.setPreferredSize(new Dimension(130, 40));
        search.setMaximumSize(new Dimension(130, 40));
        search.addActionListener(e -> search());
        g.weightx = 0;
        g.insets = new Insets(18, 0, 0, 0);
        row.add(search, g);

        card.setLayout(new BorderLayout());
        card.add(row);
        return card;
    }

    private JPanel filter(String label, JComponent field) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(UI.label(label));
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        return panel;
    }

    private void search() {
        resultsPanel.removeAll();

        List<Job> jobs = new JobDAO().searchJobs(
                keywordField.getText().trim(),
                skillField.getText().trim());

        if (jobs.isEmpty()) {
            resultsPanel.add(emptyResult());
        } else {
            for (Job job : jobs) {
                resultsPanel.add(jobCard(job));
                resultsPanel.add(Box.createVerticalStrut(12));
            }
        }

        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    private JPanel emptyResult() {
        GlassPanel card = UI.card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 25, 25, 25));
        card.add(UI.muted("No jobs found. Try another keyword or skill."));
        return card;
    }

    private JPanel jobCard(Job job) {
        GlassPanel card = UI.card();
        card.setBorder(new EmptyBorder(16, 18, 16, 18));
        card.setLayout(new BorderLayout(15, 8));

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        info.add(UI.title(job.getTitle(), 18));
        info.add(Box.createVerticalStrut(6));
        info.add(UI.muted("Company: " + job.getCompanyInfo()));
        info.add(UI.muted("Skills: " + job.getSkills()));
        info.add(UI.muted("Apply before: " + job.getLastDate()));

        JButton apply = UI.primary("Apply");
        apply.setPreferredSize(new Dimension(110, 40));
        apply.setMaximumSize(new Dimension(110, 40));
        apply.addActionListener(e -> new ApplyJobForm(employee, job));

        card.add(info, BorderLayout.CENTER);
        card.add(apply, BorderLayout.EAST);
        return card;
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

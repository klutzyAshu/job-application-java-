package ui;

import dao.JobDAO;
import model.Job;
import model.User;
import util.Theme;
import util.UI;
import util.Utils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Date;

public class PostJobForm extends JFrame {

    private final User employer;
    private JTextField titleField;
    private JTextField qualificationsField;
    private JTextField skillsField;
    private JTextArea companyInfoArea;
    private JSpinner datePostedSpinner;
    private JSpinner lastDateSpinner;
    private JButton themeButton;

    public PostJobForm(User employer) {
        this.employer = employer;

        setTitle("getHired - Post Job");
        setSize(760, 650);
        setMinimumSize(new Dimension(650, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        build();
        setVisible(true);
    }

    private void build() {
        BackgroundPanel root = UI.background();
        setContentPane(root);

        root.add(createTopBar(), BorderLayout.NORTH);
        root.add(createForm(), BorderLayout.CENTER);
        UI.addFooter(root, "getHired • Create a new opportunity");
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

    private JPanel createForm() {
        GlassPanel card = UI.card();
        card.setBorder(new EmptyBorder(28, 35, 28, 35));

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        form.add(UI.title("Post a New Job", 26));
        form.add(Box.createVerticalStrut(4));
        form.add(UI.muted("Share an opportunity with job seekers."));
        form.add(Box.createVerticalStrut(18));

        titleField = addText(form, "Job Title", "e.g. Java Developer");
        qualificationsField = addText(form, "Qualifications", "e.g. B.Tech / Diploma");
        skillsField = addText(form, "Skills", "e.g. Java, SQL, Git");

        form.add(UI.label("Company Information"));
        companyInfoArea = new JTextArea(3, 30);
        companyInfoArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        companyInfoArea.setLineWrap(true);
        companyInfoArea.setWrapStyleWord(true);
        companyInfoArea.setForeground(Theme.text());
        companyInfoArea.setBackground(Theme.input());
        companyInfoArea.setBorder(new EmptyBorder(8, 10, 8, 10));
        JScrollPane companyScroll = new JScrollPane(companyInfoArea);
        companyScroll.setPreferredSize(new Dimension(500, 75));
        companyScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        form.add(Box.createVerticalStrut(6));
        form.add(companyScroll);
        form.add(Box.createVerticalStrut(12));

        JPanel dates = new JPanel(new GridLayout(1, 2, 15, 0));
        dates.setOpaque(false);

        datePostedSpinner = new JSpinner(new SpinnerDateModel());
        lastDateSpinner = new JSpinner(new SpinnerDateModel());
        dates.add(dateBox("Date Posted", datePostedSpinner));
        dates.add(dateBox("Last Date", lastDateSpinner));

        form.add(dates);
        form.add(Box.createVerticalStrut(18));

        JButton submit = UI.primary("Publish Job");
        submit.addActionListener(e -> postJob());
        form.add(submit);

        JPanel wrap = new JPanel(new GridBagLayout());
        wrap.setOpaque(false);
        wrap.add(card);

        card.setLayout(new BorderLayout());
        card.add(form, BorderLayout.CENTER);
        return wrap;
    }

    private JTextField addText(JPanel form, String label, String hint) {
        form.add(UI.label(label));
        JTextField field = UI.field(hint);
        form.add(Box.createVerticalStrut(6));
        form.add(field);
        form.add(Box.createVerticalStrut(11));
        return field;
    }

    private JPanel dateBox(String label, JSpinner spinner) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(UI.label(label));
        panel.add(Box.createVerticalStrut(5));
        panel.add(spinner);
        return panel;
    }

    private void postJob() {
        String title = titleField.getText().trim();
        String qualifications = qualificationsField.getText().trim();
        String skills = skillsField.getText().trim();
        String companyInfo = companyInfoArea.getText().trim();

        if (Utils.isEmpty(title) || Utils.isEmpty(qualifications)
                || Utils.isEmpty(skills) || Utils.isEmpty(companyInfo)) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date posted = (Date) datePostedSpinner.getValue();
        Date last = (Date) lastDateSpinner.getValue();

        if (last.before(posted)) {
            JOptionPane.showMessageDialog(this,
                    "Last date cannot be before the posting date.",
                    "Invalid Date", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Job job = new Job();
        job.setEmployerId(employer.getId());
        job.setTitle(title);
        job.setQualifications(qualifications);
        job.setSkills(skills);
        job.setCompanyInfo(companyInfo);
        job.setDatePosted(posted);
        job.setLastDate(last);

        if (new JobDAO().postJob(job)) {
            JOptionPane.showMessageDialog(this,
                    "Job posted successfully!",
                    "getHired", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to post the job.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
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
        companyInfoArea.setForeground(Theme.text());
        companyInfoArea.setBackground(Theme.input());
        UI.refresh(this);
    }
}

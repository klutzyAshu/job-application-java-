package ui;

import dao.ApplicationDAO;
import model.Application;
import model.Job;
import model.User;
import util.Theme;
import util.UI;
import util.Utils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.Date;

public class ApplyJobForm extends JFrame {

    private final User employee;
    private final Job job;
    private JTextArea coverLetterArea;
    private JButton uploadButton;
    private JButton themeButton;
    private File resume;

    public ApplyJobForm(User employee, Job job) {
        this.employee = employee;
        this.job = job;

        setTitle("getHired - Apply for " + job.getTitle());
        setSize(700, 560);
        setMinimumSize(new Dimension(600, 500));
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
        UI.addFooter(root, "getHired • Submit your application");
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
        card.setLayout(new BorderLayout(0, 15));

        JPanel head = new JPanel();
        head.setOpaque(false);
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.add(UI.title("Apply for " + job.getTitle(), 24));
        head.add(Box.createVerticalStrut(5));
        head.add(UI.muted("Send your cover letter and resume."));
        card.add(head, BorderLayout.NORTH);

        coverLetterArea = new JTextArea(8, 30);
        coverLetterArea.setLineWrap(true);
        coverLetterArea.setWrapStyleWord(true);
        coverLetterArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        coverLetterArea.setBorder(new EmptyBorder(10, 12, 10, 12));

        JScrollPane scroll = new JScrollPane(coverLetterArea);
        card.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(10, 0));
        bottom.setOpaque(false);

        uploadButton = UI.secondary("Choose Resume");
        uploadButton.setPreferredSize(new Dimension(170, 40));
        uploadButton.addActionListener(e -> chooseResume());

        JButton submit = UI.primary("Submit Application");
        submit.setPreferredSize(new Dimension(190, 40));
        submit.addActionListener(e -> submit());

        bottom.add(uploadButton, BorderLayout.WEST);
        bottom.add(submit, BorderLayout.EAST);
        card.add(bottom, BorderLayout.SOUTH);

        JPanel wrap = new JPanel(new GridBagLayout());
        wrap.setOpaque(false);
        wrap.add(card);
        return wrap;
    }

    private void chooseResume() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select your resume");

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            resume = chooser.getSelectedFile();
            uploadButton.setText("✓ " + resume.getName());
        }
    }

    private void submit() {
        if (resume == null || Utils.isEmpty(coverLetterArea.getText())) {
            JOptionPane.showMessageDialog(this,
                    "Please choose a resume and write a cover letter.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (FileInputStream input = new FileInputStream(resume)) {
            Application app = new Application();
            app.setJobId(job.getId());
            app.setEmployeeId(employee.getId());
            app.setResume(input.readAllBytes());
            app.setCoverLetter(coverLetterArea.getText().trim());
            app.setDateApplied(new Date());

            if (new ApplicationDAO().submitApplication(app)) {
                JOptionPane.showMessageDialog(this,
                        "Application submitted successfully!",
                        "getHired", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Could not submit the application.",
                        "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not read the selected resume.",
                    "File Error", JOptionPane.ERROR_MESSAGE);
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
        coverLetterArea.setForeground(Theme.text());
        coverLetterArea.setBackground(Theme.input());
        UI.refresh(this);
    }
}

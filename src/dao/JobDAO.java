package dao;

import model.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    public boolean postJob(Job job) {
        String sql = "INSERT INTO jobs (employer_id, title, qualifications, skills, company_info, date_posted, last_date) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, job.getEmployerId());
            stmt.setString(2, job.getTitle());
            stmt.setString(3, job.getQualifications());
            stmt.setString(4, job.getSkills());
            stmt.setString(5, job.getCompanyInfo());
            stmt.setDate(6, new java.sql.Date(job.getDatePosted().getTime()));
            stmt.setDate(7, new java.sql.Date(job.getLastDate().getTime()));

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Updated search method — no qualifications
    public List<Job> searchJobs(String keyword, String skillFilter) {
        List<Job> jobs = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM jobs WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (keyword != null && !keyword.isEmpty()) {
            sql.append(" AND title LIKE ?");
            params.add("%" + keyword + "%");
        }

        if (skillFilter != null && !skillFilter.isEmpty()) {
            sql.append(" AND skills LIKE ?");
            params.add("%" + skillFilter + "%");
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setString(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setQualifications(rs.getString("qualifications")); // Still present
                job.setSkills(rs.getString("skills"));
                job.setCompanyInfo(rs.getString("company_info"));
                job.setDatePosted(rs.getDate("date_posted"));
                job.setLastDate(rs.getDate("last_date"));
                jobs.add(job);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return jobs;
    }

    public Job getJobById(int jobId) {
        String sql = "SELECT * FROM jobs WHERE id = ?";
        Job job = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setQualifications(rs.getString("qualifications"));
                job.setSkills(rs.getString("skills"));
                job.setCompanyInfo(rs.getString("company_info"));
                job.setDatePosted(rs.getDate("date_posted"));
                job.setLastDate(rs.getDate("last_date"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return job;
    }

    public List<Job> getJobsByEmployer(int employerId) {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs WHERE employer_id = ? ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, employerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                jobs.add(readJob(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return jobs;
    }

    private Job readJob(ResultSet rs) throws SQLException {
        Job job = new Job();
        job.setId(rs.getInt("id"));
        job.setEmployerId(rs.getInt("employer_id"));
        job.setTitle(rs.getString("title"));
        job.setQualifications(rs.getString("qualifications"));
        job.setSkills(rs.getString("skills"));
        job.setCompanyInfo(rs.getString("company_info"));
        job.setDatePosted(rs.getDate("date_posted"));
        job.setLastDate(rs.getDate("last_date"));
        return job;
    }
}

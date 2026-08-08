package dao;

import model.Application;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    public boolean submitApplication(Application app) {
        String sql = "INSERT INTO applications (job_id, employee_id, resume, cover_letter, date_applied) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, app.getJobId());
            stmt.setInt(2, app.getEmployeeId());
            stmt.setBytes(3, app.getResume());
            stmt.setString(4, app.getCoverLetter());
            stmt.setDate(5, new java.sql.Date(app.getDateApplied().getTime()));

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Application> getApplicationsByEmployee(int employeeId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications WHERE employee_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Application app = new Application();
                app.setId(rs.getInt("id"));
                app.setJobId(rs.getInt("job_id"));
                app.setEmployeeId(rs.getInt("employee_id"));
                app.setResume(rs.getBytes("resume"));
                app.setCoverLetter(rs.getString("cover_letter"));
                app.setDateApplied(rs.getDate("date_applied"));
                applications.add(app);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return applications;
    }

    public List<Application> getApplicationsByJob(int jobId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications WHERE job_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, jobId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Application app = new Application();
                app.setId(rs.getInt("id"));
                app.setJobId(rs.getInt("job_id"));
                app.setEmployeeId(rs.getInt("employee_id"));
                app.setResume(rs.getBytes("resume"));
                app.setCoverLetter(rs.getString("cover_letter"));
                app.setDateApplied(rs.getDate("date_applied"));
                applications.add(app);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return applications;
    }
}

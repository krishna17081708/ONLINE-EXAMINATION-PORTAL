package OnlineExamSwing.dao;

import OnlineExamSwing.model.Result;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResultDao {
    public void saveResult(Result r) {
        String query = "INSERT INTO results (username, exam_id, score, total_marks) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, r.getUsername());
            pst.setInt(2, r.getExamId());
            pst.setInt(3, r.getScore());
            pst.setInt(4, r.getTotalMarks());
            pst.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Fetch for Admin (All) or Student (Specific)
    public List<Result> getResults(String username) {
        List<Result> list = new ArrayList<>();
        // If username is null, fetch all (Admin). Else fetch specific (Student)
        String query = (username == null) ? "SELECT * FROM results" : "SELECT * FROM results WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            if (username != null) pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                list.add(new Result(rs.getInt("id"), rs.getString("username"), 
                         rs.getInt("exam_id"), rs.getInt("score"), rs.getInt("total_marks")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
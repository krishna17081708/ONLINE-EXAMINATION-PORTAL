package OnlineExamSwing.dao;

import OnlineExamSwing.model.Exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExamDao {
    
    // 1. Add Exam
    public boolean addExam(Exam exam) {
        String query = "INSERT INTO exams (title, duration_minutes) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, exam.getTitle());
            pst.setInt(2, exam.getDurationMinutes());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Fetch Exam Duration (For the Timer)
    public int getExamDuration(int examId) {
        int duration = 0; 
        String query = "SELECT duration_minutes FROM exams WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, examId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                duration = rs.getInt("duration_minutes");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return duration; 
    }

    // 3. Delete Exam (NEW - Also deletes associated questions!)
    public boolean deleteExam(int examId) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // First, delete all questions linked to this exam
            String deleteQuestions = "DELETE FROM questions WHERE exam_id = ?";
            try (PreparedStatement pst1 = conn.prepareStatement(deleteQuestions)) {
                pst1.setInt(1, examId);
                pst1.executeUpdate();
            }
            // Then, delete the exam itself
            String deleteExam = "DELETE FROM exams WHERE id = ?";
            try (PreparedStatement pst2 = conn.prepareStatement(deleteExam)) {
                pst2.setInt(1, examId);
                return pst2.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
package OnlineExamSwing.dao;

import OnlineExamSwing.model.Question;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuestionDao {
    
    // 1. ADD QUESTION (Updated to include marks)
    public boolean addQuestion(Question q) {
        String query = "INSERT INTO questions (exam_id, question_text, opt1, opt2, opt3, opt4, correct_answer, marks) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, q.getExamId());
            pst.setString(2, q.getQuestionText());
            pst.setString(3, q.getOpt1());
            pst.setString(4, q.getOpt2());
            pst.setString(5, q.getOpt3());
            pst.setString(6, q.getOpt4());
            pst.setString(7, q.getCorrectAnswer());
            pst.setInt(8, q.getMarks()); // Add marks
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. FETCH QUESTIONS (Updated to include marks)
    public List<Question> getQuestionsByExamId(int examId) {
        List<Question> questions = new ArrayList<>();
        String query = "SELECT * FROM questions WHERE exam_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, examId);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                Question q = new Question(
                    rs.getInt("id"),
                    rs.getInt("exam_id"),
                    rs.getString("question_text"),
                    rs.getString("opt1"),
                    rs.getString("opt2"),
                    rs.getString("opt3"),
                    rs.getString("opt4"),
                    rs.getString("correct_answer"),
                    rs.getInt("marks") // Fetch marks
                );
                questions.add(q);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    // 3. UPDATE QUESTION (NEW)
    public boolean updateQuestion(Question q) {
        String query = "UPDATE questions SET exam_id=?, question_text=?, opt1=?, opt2=?, opt3=?, opt4=?, correct_answer=?, marks=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, q.getExamId());
            pst.setString(2, q.getQuestionText());
            pst.setString(3, q.getOpt1());
            pst.setString(4, q.getOpt2());
            pst.setString(5, q.getOpt3());
            pst.setString(6, q.getOpt4());
            pst.setString(7, q.getCorrectAnswer());
            pst.setInt(8, q.getMarks());
            pst.setInt(9, q.getId()); // The ID of the question to update
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. DELETE QUESTION (NEW)
    public boolean deleteQuestion(int id) {
        String query = "DELETE FROM questions WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
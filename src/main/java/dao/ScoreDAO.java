package dao;

import model.Score;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreDAO {

    public void insert(Score sc) {
        String sql = "INSERT INTO student_score_t(student_id, subject_id, score1, score2) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sc.getStudentId());
            ps.setInt(2, sc.getSubjectId());
            ps.setDouble(3, sc.getScore1());
            ps.setDouble(4, sc.getScore2());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Score> getAll() {
        List<Score> list = new ArrayList<>();
        String sql = "SELECT * FROM student_score_t";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Score sc = new Score();
                sc.setStudentId(rs.getInt("student_id"));
                sc.setSubjectId(rs.getInt("subject_id"));
                sc.setScore1(rs.getDouble("score1"));
                sc.setScore2(rs.getDouble("score2"));
                list.add(sc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Score> findByStudentId(int studentId) {
        List<Score> list = new ArrayList<>();
        String sql = "SELECT * FROM student_score_t WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Score sc = new Score();
                    sc.setStudentId(rs.getInt("student_id"));
                    sc.setSubjectId(rs.getInt("subject_id"));
                    sc.setScore1(rs.getDouble("score1"));
                    sc.setScore2(rs.getDouble("score2"));
                    list.add(sc);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

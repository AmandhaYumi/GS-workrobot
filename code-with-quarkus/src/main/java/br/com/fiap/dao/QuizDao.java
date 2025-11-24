package br.com.fiap.dao;

import br.com.fiap.models.Quiz;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDao {

    private Connection con;

    public QuizDao(Connection con) {
        this.con = con;
    }

    public List<Quiz> buscarTodos() throws SQLException {
        String sql = "SELECT * FROM quiz";
        List<Quiz> quizzes = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Quiz quiz = new Quiz(
                        rs.getInt("id_quiz"),
                        rs.getString("pergu_quiz"),
                        rs.getString("resp_quiz"),
                        rs.getString("resul_quiz")
                );
                quizzes.add(quiz);
            }
        }
        return quizzes;
    }

    public Quiz buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM quiz WHERE id_quiz = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Quiz(
                            rs.getInt("id_quiz"),
                            rs.getString("pergu_quiz"),
                            rs.getString("resp_quiz"),
                            rs.getString("resul_quiz")
                    );
                }
            }
        }
        return null;
    }

    public void inserir(Quiz quiz) throws SQLException {
        String sql = "INSERT INTO quiz (id_quiz, pergu_quiz, resp_quiz, resul_quiz) " +
                "VALUES (seq_quiz.nextval, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, new String[]{"id_quiz"})) {
            ps.setString(1, quiz.getPerguQuiz());
            ps.setString(2, quiz.getRespQuiz());
            ps.setString(3, quiz.getResulQuiz());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    quiz.setIdQuiz(rs.getInt(1));
                }
            }
        }
    }

    public boolean atualizar(Quiz quiz) throws SQLException {
        String sql = "UPDATE quiz SET pergu_quiz = ?, resp_quiz = ?, resul_quiz = ? " +
                "WHERE id_quiz = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, quiz.getPerguQuiz());
            ps.setString(2, quiz.getRespQuiz());
            ps.setString(3, quiz.getResulQuiz());
            ps.setInt(4, quiz.getIdQuiz());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM quiz WHERE id_quiz = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
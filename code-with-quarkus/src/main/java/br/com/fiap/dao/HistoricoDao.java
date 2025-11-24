package br.com.fiap.dao;

import br.com.fiap.models.Historico;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HistoricoDao {

    private Connection con;

    public HistoricoDao(Connection con) {
        this.con = con;
    }

    public List<Historico> buscarTodos() throws SQLException {
        String sql = "SELECT * FROM historico";
        List<Historico> historicos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Historico historico = new Historico(
                        rs.getInt("id_hist"),
                        rs.getString("cadast_hist"),
                        rs.getString("curso_hist"),
                        rs.getString("profiss_hist"),
                        rs.getInt("fk_quiz")
                );
                historicos.add(historico);
            }
        }
        return historicos;
    }

    public Historico buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM historico WHERE id_hist = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Historico(
                            rs.getInt("id_hist"),
                            rs.getString("cadast_hist"),
                            rs.getString("curso_hist"),
                            rs.getString("profiss_hist"),
                            rs.getInt("fk_quiz")
                    );
                }
            }
        }
        return null;
    }

    public void inserir(Historico historico) throws SQLException {
        String sql = "INSERT INTO historico (id_hist, cadast_hist, curso_hist, profiss_hist, fk_quiz) " +
                "VALUES (seq_historico.nextval, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, new String[]{"id_hist"})) {
            ps.setString(1, historico.getCadastHist());
            ps.setString(2, historico.getCursoHist());
            ps.setString(3, historico.getProfissHist());
            ps.setInt(4, historico.getFkQuiz());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    historico.setIdHist(rs.getInt(1));
                }
            }
        }
    }

    public boolean atualizar(Historico historico) throws SQLException {
        String sql = "UPDATE historico SET cadast_hist = ?, curso_hist = ?, profiss_hist = ?, fk_quiz = ? " +
                "WHERE id_hist = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, historico.getCadastHist());
            ps.setString(2, historico.getCursoHist());
            ps.setString(3, historico.getProfissHist());
            ps.setInt(4, historico.getFkQuiz());
            ps.setInt(5, historico.getIdHist());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM historico WHERE id_hist = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Historico> buscarPorQuiz(int fkQuiz) throws SQLException {
        String sql = "SELECT * FROM historico WHERE fk_quiz = ?";
        List<Historico> historicos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkQuiz);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Historico historico = new Historico(
                            rs.getInt("id_hist"),
                            rs.getString("cadast_hist"),
                            rs.getString("curso_hist"),
                            rs.getString("profiss_hist"),
                            rs.getInt("fk_quiz")
                    );
                    historicos.add(historico);
                }
            }
        }
        return historicos;
    }
}
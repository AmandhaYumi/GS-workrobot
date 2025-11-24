package br.com.fiap.dao;

import br.com.fiap.models.ProfCurso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfCursoDao {

    private Connection con;

    public ProfCursoDao(Connection con) {
        this.con = con;
    }

    public List<ProfCurso> buscarTodos() throws SQLException {
        String sql = "SELECT * FROM prof_curso";
        List<ProfCurso> profCursos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ProfCurso profCurso = new ProfCurso(
                        rs.getInt("fk_prof"),
                        rs.getInt("fk_curso")
                );
                profCursos.add(profCurso);
            }
        }
        return profCursos;
    }

    public List<ProfCurso> buscarPorProf(int fkProf) throws SQLException {
        String sql = "SELECT * FROM prof_curso WHERE fk_prof = ?";
        List<ProfCurso> profCursos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkProf);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProfCurso profCurso = new ProfCurso(
                            rs.getInt("fk_prof"),
                            rs.getInt("fk_curso")
                    );
                    profCursos.add(profCurso);
                }
            }
        }
        return profCursos;
    }

    public List<ProfCurso> buscarPorCurso(int fkCurso) throws SQLException {
        String sql = "SELECT * FROM prof_curso WHERE fk_curso = ?";
        List<ProfCurso> profCursos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkCurso);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProfCurso profCurso = new ProfCurso(
                            rs.getInt("fk_prof"),
                            rs.getInt("fk_curso")
                    );
                    profCursos.add(profCurso);
                }
            }
        }
        return profCursos;
    }

    public void inserir(ProfCurso profCurso) throws SQLException {
        String sql = "INSERT INTO prof_curso (fk_prof, fk_curso) VALUES (?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, profCurso.getFkProf());
            ps.setInt(2, profCurso.getFkCurso());
            ps.executeUpdate();
        }
    }

    public boolean deletar(int fkProf, int fkCurso) throws SQLException {
        String sql = "DELETE FROM prof_curso WHERE fk_prof = ? AND fk_curso = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkProf);
            ps.setInt(2, fkCurso);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletarPorProf(int fkProf) throws SQLException {
        String sql = "DELETE FROM prof_curso WHERE fk_prof = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkProf);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletarPorCurso(int fkCurso) throws SQLException {
        String sql = "DELETE FROM prof_curso WHERE fk_curso = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkCurso);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean existeRelacionamento(int fkProf, int fkCurso) throws SQLException {
        String sql = "SELECT 1 FROM prof_curso WHERE fk_prof = ? AND fk_curso = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkProf);
            ps.setInt(2, fkCurso);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
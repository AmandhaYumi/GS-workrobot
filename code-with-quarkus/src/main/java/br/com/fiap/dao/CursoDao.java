package br.com.fiap.dao;

import br.com.fiap.models.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDao {

    private Connection con;

    public CursoDao(Connection con) {
        this.con = con;
    }

    public List<Curso> buscarTodos() throws SQLException {
        String sql = "SELECT * FROM curso";
        List<Curso> cursos = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Curso curso = new Curso(
                        rs.getInt("id_curso"),
                        rs.getString("nome_curso"),
                        rs.getString("duracao_curso"),
                        rs.getString("descricao_curso")
                );
                cursos.add(curso);
            }
        }
        return cursos;
    }

    public Curso buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM curso WHERE id_curso = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Curso(
                            rs.getInt("id_curso"),
                            rs.getString("nome_curso"),
                            rs.getString("duracao_curso"),
                            rs.getString("descricao_curso")
                    );
                }
            }
        }
        return null;
    }

    public void inserir(Curso curso) throws SQLException {
        String sql = "INSERT INTO curso (id_curso, nome_curso, duracao_curso, descricao_curso) " +
                "VALUES (seq_curso.nextval, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, new String[]{"id_curso"})) {
            ps.setString(1, curso.getNomeCurso());
            ps.setString(2, curso.getDuracaoCurso());
            ps.setString(3, curso.getDescricaoCurso());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    curso.setIdCurso(rs.getInt(1));
                }
            }
        }
    }

    public boolean atualizar(Curso curso) throws SQLException {
        String sql = "UPDATE curso SET nome_curso = ?, duracao_curso = ?, descricao_curso = ? " +
                "WHERE id_curso = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, curso.getNomeCurso());
            ps.setString(2, curso.getDuracaoCurso());
            ps.setString(3, curso.getDescricaoCurso());
            ps.setInt(4, curso.getIdCurso());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM curso WHERE id_curso = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
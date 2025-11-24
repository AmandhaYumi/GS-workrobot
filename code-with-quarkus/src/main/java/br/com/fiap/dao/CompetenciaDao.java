package br.com.fiap.dao;

import br.com.fiap.models.Competencia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompetenciaDao {

    private Connection con;

    public CompetenciaDao(Connection con) {
        this.con = con;
    }

    public List<Competencia> buscarTodas() throws SQLException {
        String sql = "SELECT * FROM competencia";
        List<Competencia> competencias = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Competencia competencia = new Competencia(
                        rs.getInt("id_comp"),
                        rs.getString("nome_comp"),
                        rs.getString("descricao_comp"),
                        rs.getString("tendencia_comp"),
                        rs.getInt("fk_usu")
                );
                competencias.add(competencia);
            }
        }
        return competencias;
    }

    public Competencia buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM competencia WHERE id_comp = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Competencia(
                            rs.getInt("id_comp"),
                            rs.getString("nome_comp"),
                            rs.getString("descricao_comp"),
                            rs.getString("tendencia_comp"),
                            rs.getInt("fk_usu")
                    );
                }
            }
        }
        return null;
    }

    public void inserir(Competencia competencia) throws SQLException {
        String sql = "INSERT INTO competencia (id_comp, nome_comp, descricao_comp, tendencia_comp, fk_usu) " +
                "VALUES (seq_competencia.nextval, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, new String[]{"id_comp"})) {
            ps.setString(1, competencia.getNomeComp());
            ps.setString(2, competencia.getDescricaoComp());
            ps.setString(3, competencia.getTendenciaComp());
            ps.setInt(4, competencia.getFkUsu());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    competencia.setIdComp(rs.getInt(1));
                }
            }
        }
    }

    public boolean atualizar(Competencia competencia) throws SQLException {
        String sql = "UPDATE competencia SET nome_comp = ?, descricao_comp = ?, tendencia_comp = ?, fk_usu = ? " +
                "WHERE id_comp = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, competencia.getNomeComp());
            ps.setString(2, competencia.getDescricaoComp());
            ps.setString(3, competencia.getTendenciaComp());
            ps.setInt(4, competencia.getFkUsu());
            ps.setInt(5, competencia.getIdComp());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM competencia WHERE id_comp = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Competencia> buscarPorTendencia(String tendencia) throws SQLException {
        String sql = "SELECT * FROM competencia WHERE tendencia_comp = ?";
        List<Competencia> competencias = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tendencia);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Competencia competencia = new Competencia(
                            rs.getInt("id_comp"),
                            rs.getString("nome_comp"),
                            rs.getString("descricao_comp"),
                            rs.getString("tendencia_comp"),
                            rs.getInt("fk_usu")
                    );
                    competencias.add(competencia);
                }
            }
        }
        return competencias;
    }

    public List<Competencia> buscarPorUsuario(int fkUsu) throws SQLException {
        String sql = "SELECT * FROM competencia WHERE fk_usu = ?";
        List<Competencia> competencias = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkUsu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Competencia competencia = new Competencia(
                            rs.getInt("id_comp"),
                            rs.getString("nome_comp"),
                            rs.getString("descricao_comp"),
                            rs.getString("tendencia_comp"),
                            rs.getInt("fk_usu")
                    );
                    competencias.add(competencia);
                }
            }
        }
        return competencias;
    }
}
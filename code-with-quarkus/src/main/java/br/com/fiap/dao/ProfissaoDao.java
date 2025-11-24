package br.com.fiap.dao;

import br.com.fiap.models.Profissao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfissaoDao {

    private Connection con;

    public ProfissaoDao(Connection con) {
        this.con = con;
    }

    public List<Profissao> buscarTodas() throws SQLException {
        String sql = "SELECT * FROM profissao";
        List<Profissao> profissoes = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Profissao profissao = new Profissao(
                        rs.getInt("id_prof"),
                        rs.getString("nome_prof"),
                        rs.getString("descricao_prof"),
                        rs.getString("tendencia_prof"),
                        rs.getDouble("salario_prof")
                );
                profissoes.add(profissao);
            }
        }
        return profissoes;
    }

    public Profissao buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM profissao WHERE id_prof = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Profissao(
                            rs.getInt("id_prof"),
                            rs.getString("nome_prof"),
                            rs.getString("descricao_prof"),
                            rs.getString("tendencia_prof"),
                            rs.getDouble("salario_prof")
                    );
                }
            }
        }
        return null;
    }

    public void inserir(Profissao profissao) throws SQLException {
        String sql = "INSERT INTO profissao (id_prof, nome_prof, descricao_prof, tendencia_prof, salario_prof) " +
                "VALUES (seq_profissao.nextval, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, new String[]{"id_prof"})) {
            ps.setString(1, profissao.getNomeProf());
            ps.setString(2, profissao.getDescricaoProf());
            ps.setString(3, profissao.getTendenciaProf());
            ps.setDouble(4, profissao.getSalarioProf());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    profissao.setIdProf(rs.getInt(1));
                }
            }
        }
    }

    public boolean atualizar(Profissao profissao) throws SQLException {
        String sql = "UPDATE profissao SET nome_prof = ?, descricao_prof = ?, tendencia_prof = ?, salario_prof = ? " +
                "WHERE id_prof = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, profissao.getNomeProf());
            ps.setString(2, profissao.getDescricaoProf());
            ps.setString(3, profissao.getTendenciaProf());
            ps.setDouble(4, profissao.getSalarioProf());
            ps.setInt(5, profissao.getIdProf());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM profissao WHERE id_prof = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Profissao> buscarPorTendencia(String tendencia) throws SQLException {
        String sql = "SELECT * FROM profissao WHERE tendencia_prof = ?";
        List<Profissao> profissoes = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tendencia);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Profissao profissao = new Profissao(
                            rs.getInt("id_prof"),
                            rs.getString("nome_prof"),
                            rs.getString("descricao_prof"),
                            rs.getString("tendencia_prof"),
                            rs.getDouble("salario_prof")
                    );
                    profissoes.add(profissao);
                }
            }
        }
        return profissoes;
    }
}
package br.com.fiap.dao;

import br.com.fiap.models.ProfComp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProfCompDao {

    private final Connection con;

    public ProfCompDao(Connection con) {
        this.con = con;
    }

    public void inserir(ProfComp pc) throws Exception {
        String sql = "INSERT INTO prof_comp (fk_prof, fk_competencia) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pc.getFkProf());
            ps.setInt(2, pc.getFkCompetencia());
            ps.executeUpdate();
        }
    }

    public boolean deletar(int fkProf, int fkCompetencia) throws Exception {
        String sql = "DELETE FROM prof_comp WHERE fk_prof = ? AND fk_competencia = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkProf);
            ps.setInt(2, fkCompetencia);
            return ps.executeUpdate() > 0;
        }
    }

    public List<ProfComp> buscarTodos() throws Exception {
        List<ProfComp> lista = new ArrayList<>();
        String sql = "SELECT * FROM prof_comp ORDER BY fk_prof, fk_competencia";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new ProfComp(
                        rs.getInt("fk_prof"),
                        rs.getInt("fk_competencia")
                ));
            }
        }

        return lista;
    }

    public List<ProfComp> buscarPorProf(int fkProf) throws Exception {
        List<ProfComp> lista = new ArrayList<>();
        String sql = "SELECT * FROM prof_comp WHERE fk_prof = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkProf);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new ProfComp(
                            rs.getInt("fk_prof"),
                            rs.getInt("fk_competencia")
                    ));
                }
            }
        }

        return lista;
    }

    public List<ProfComp> buscarPorCompetencia(int fkCompetencia) throws Exception {
        List<ProfComp> lista = new ArrayList<>();
        String sql = "SELECT * FROM prof_comp WHERE fk_competencia = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, fkCompetencia);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new ProfComp(
                            rs.getInt("fk_prof"),
                            rs.getInt("fk_competencia")
                    ));
                }
            }
        }

        return lista;
    }
}

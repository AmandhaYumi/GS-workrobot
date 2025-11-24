package br.com.fiap.dao;

import br.com.fiap.models.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDao {

    private final Connection con;

    public UsuarioDao(Connection con) {
        this.con = con;
    }

    public void inserir(Usuario usuario) {
        String sql = "INSERT INTO usuario (id_usu, nome_usu, email_usu, senha_usu, celular_usu) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, usuario.getIdUsu());
            ps.setString(2, usuario.getNomeUsu());
            ps.setString(3, usuario.getEmailUsu());
            ps.setString(4, usuario.getSenhaUsu());
            ps.setString(5, usuario.getCelularUsu());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void atualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nome_usu = ?, email_usu = ?, senha_usu = ?, celular_usu = ? WHERE id_usu = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario.getNomeUsu());
            ps.setString(2, usuario.getEmailUsu());
            ps.setString(3, usuario.getSenhaUsu());
            ps.setString(4, usuario.getCelularUsu());
            ps.setInt(5, usuario.getIdUsu());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM usuario WHERE id_usu = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Usuario buscarPorId(int id) {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuario WHERE id_usu = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario(
                            rs.getInt("id_usu"),
                            rs.getString("nome_usu"),
                            rs.getString("email_usu"),
                            rs.getString("senha_usu"),
                            rs.getString("celular_usu")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuario;
    }

    public List<Usuario> buscarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario ORDER BY id_usu";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Usuario(
                        rs.getInt("id_usu"),
                        rs.getString("nome_usu"),
                        rs.getString("email_usu"),
                        rs.getString("senha_usu"),
                        rs.getString("celular_usu")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}

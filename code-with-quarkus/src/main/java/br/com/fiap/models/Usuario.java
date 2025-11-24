package br.com.fiap.models;

public class Usuario {

    private int idUsu;
    private String nomeUsu;
    private String emailUsu;
    private String senhaUsu;
    private String celularUsu;

    public Usuario() {
    }

    public Usuario(int idUsu, String nomeUsu, String emailUsu, String senhaUsu, String celularUsu) {
        this.idUsu = idUsu;
        this.nomeUsu = nomeUsu;
        this.emailUsu = emailUsu;
        this.senhaUsu = senhaUsu;
        this.celularUsu = celularUsu;
    }

    public int getIdUsu() {
        return idUsu;
    }

    public void setIdUsu(int idUsu) {
        this.idUsu = idUsu;
    }

    public String getNomeUsu() {
        return nomeUsu;
    }

    public void setNomeUsu(String nomeUsu) {
        this.nomeUsu = nomeUsu;
    }

    public String getEmailUsu() {
        return emailUsu;
    }

    public void setEmailUsu(String emailUsu) {
        this.emailUsu = emailUsu;
    }

    public String getSenhaUsu() {
        return senhaUsu;
    }

    public void setSenhaUsu(String senhaUsu) {
        this.senhaUsu = senhaUsu;
    }

    public String getCelularUsu() {
        return celularUsu;
    }

    public void setCelularUsu(String celularUsu) {
        this.celularUsu = celularUsu;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsu=" + idUsu +
                ", nomeUsu='" + nomeUsu + '\'' +
                ", emailUsu='" + emailUsu + '\'' +
                ", senhaUsu='" + senhaUsu + '\'' +
                ", celularUsu='" + celularUsu + '\'' +
                '}';
    }
}

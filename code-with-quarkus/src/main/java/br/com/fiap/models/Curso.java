package br.com.fiap.models;

public class Curso {

    private int idCurso;
    private String nomeCurso;
    private String duracaoCurso;
    private String descricaoCurso;

    public Curso() {
    }

    public Curso(int idCurso, String nomeCurso, String duracaoCurso, String descricaoCurso) {
        this.idCurso = idCurso;
        this.nomeCurso = nomeCurso;
        this.duracaoCurso = duracaoCurso;
        this.descricaoCurso = descricaoCurso;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public String getDuracaoCurso() {
        return duracaoCurso;
    }

    public void setDuracaoCurso(String duracaoCurso) {
        this.duracaoCurso = duracaoCurso;
    }

    public String getDescricaoCurso() {
        return descricaoCurso;
    }

    public void setDescricaoCurso(String descricaoCurso) {
        this.descricaoCurso = descricaoCurso;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "idCurso=" + idCurso +
                ", nomeCurso='" + nomeCurso + '\'' +
                ", duracaoCurso='" + duracaoCurso + '\'' +
                ", descricaoCurso='" + descricaoCurso + '\'' +
                '}';
    }
}
package br.com.fiap.models;

public class Profissao {
    private int idProf;
    private String nomeProf;
    private String descricaoProf;
    private String tendenciaProf;
    private double salarioProf;

    public Profissao() {}

    public Profissao(int idProf, String nomeProf, String descricaoProf, String tendenciaProf, double salarioProf) {
        this.idProf = idProf;
        this.nomeProf = nomeProf;
        this.descricaoProf = descricaoProf;
        this.tendenciaProf = tendenciaProf;
        this.salarioProf = salarioProf;
    }

    public int getIdProf() { return idProf; }
    public void setIdProf(int idProf) { this.idProf = idProf; }
    public String getNomeProf() { return nomeProf; }
    public void setNomeProf(String nomeProf) { this.nomeProf = nomeProf; }
    public String getDescricaoProf() { return descricaoProf; }
    public void setDescricaoProf(String descricaoProf) { this.descricaoProf = descricaoProf; }
    public String getTendenciaProf() { return tendenciaProf; }
    public void setTendenciaProf(String tendenciaProf) { this.tendenciaProf = tendenciaProf; }
    public double getSalarioProf() { return salarioProf; }
    public void setSalarioProf(double salarioProf) { this.salarioProf = salarioProf; }
}
package br.com.fiap.models;

public class ProfComp {

    private int fkProf;
    private int fkCompetencia;

    public ProfComp() {}

    public ProfComp(int fkProf, int fkCompetencia) {
        this.fkProf = fkProf;
        this.fkCompetencia = fkCompetencia;
    }

    public int getFkProf() {
        return fkProf;
    }

    public void setFkProf(int fkProf) {
        this.fkProf = fkProf;
    }

    public int getFkCompetencia() {
        return fkCompetencia;
    }

    public void setFkCompetencia(int fkCompetencia) {
        this.fkCompetencia = fkCompetencia;
    }

    @Override
    public String toString() {
        return "ProfComp{" +
                "fkProf=" + fkProf +
                ", fkCompetencia=" + fkCompetencia +
                '}';
    }
}

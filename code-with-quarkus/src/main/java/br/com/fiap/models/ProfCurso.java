package br.com.fiap.models;

public class ProfCurso {
    private int fkProf;
    private int fkCurso;

    public ProfCurso() {}

    public ProfCurso(int fkProf, int fkCurso) {
        this.fkProf = fkProf;
        this.fkCurso = fkCurso;
    }

    public int getFkProf() {
        return fkProf;
    }

    public void setFkProf(int fkProf) {
        this.fkProf = fkProf;
    }

    public int getFkCurso() {
        return fkCurso;
    }

    public void setFkCurso(int fkCurso) {
        this.fkCurso = fkCurso;
    }

    @Override
    public String toString() {
        return "ProfCurso{" +
                "fkProf=" + fkProf +
                ", fkCurso=" + fkCurso +
                '}';
    }
}
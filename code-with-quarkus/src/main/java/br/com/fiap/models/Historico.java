package br.com.fiap.models;

public class Historico {
    private int idHist;
    private String cadastHist;
    private String cursoHist;
    private String profissHist;
    private int fkQuiz;

    public Historico() {}

    public Historico(int idHist, String cadastHist, String cursoHist, String profissHist, int fkQuiz) {
        this.idHist = idHist;
        this.cadastHist = cadastHist;
        this.cursoHist = cursoHist;
        this.profissHist = profissHist;
        this.fkQuiz = fkQuiz;
    }

    public int getIdHist() { return idHist; }
    public void setIdHist(int idHist) { this.idHist = idHist; }
    public String getCadastHist() { return cadastHist; }
    public void setCadastHist(String cadastHist) { this.cadastHist = cadastHist; }
    public String getCursoHist() { return cursoHist; }
    public void setCursoHist(String cursoHist) { this.cursoHist = cursoHist; }
    public String getProfissHist() { return profissHist; }
    public void setProfissHist(String profissHist) { this.profissHist = profissHist; }
    public int getFkQuiz() { return fkQuiz; }
    public void setFkQuiz(int fkQuiz) { this.fkQuiz = fkQuiz; }
}
package br.com.fiap.models;

public class Quiz {

    private int idQuiz;
    private String perguQuiz;
    private String respQuiz;
    private String resulQuiz;

    public Quiz() {}

    public Quiz(int idQuiz, String perguQuiz, String respQuiz, String resulQuiz) {
        this.idQuiz = idQuiz;
        this.perguQuiz = perguQuiz;
        this.respQuiz = respQuiz;
        this.resulQuiz = resulQuiz;
    }

    public int getIdQuiz() {
        return idQuiz;
    }

    public void setIdQuiz(int idQuiz) {
        this.idQuiz = idQuiz;
    }

    public String getPerguQuiz() {
        return perguQuiz;
    }

    public void setPerguQuiz(String perguQuiz) {
        this.perguQuiz = perguQuiz;
    }

    public String getRespQuiz() {
        return respQuiz;
    }

    public void setRespQuiz(String respQuiz) {
        this.respQuiz = respQuiz;
    }

    public String getResulQuiz() {
        return resulQuiz;
    }

    public void setResulQuiz(String resulQuiz) {
        this.resulQuiz = resulQuiz;
    }

    @Override
    public String toString() {
        return "Quiz{" +
                "idQuiz=" + idQuiz +
                ", perguQuiz='" + perguQuiz + '\'' +
                ", respQuiz='" + respQuiz + '\'' +
                ", resulQuiz='" + resulQuiz + '\'' +
                '}';
    }
}
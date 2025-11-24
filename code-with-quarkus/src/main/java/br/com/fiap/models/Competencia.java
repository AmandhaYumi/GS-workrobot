package br.com.fiap.models;

public class Competencia {

    public enum TendenciaEnum {
        ALTA("Alta"),
        MEDIA("Média"),
        BAIXA("Baixa");

        private final String valor;

        TendenciaEnum(String valor) {
            this.valor = valor;
        }

        public String getValor() {
            return valor;
        }

        public static TendenciaEnum fromString(String valor) {
            for (TendenciaEnum t : TendenciaEnum.values()) {
                if (t.getValor().equalsIgnoreCase(valor)) {
                    return t;
                }
            }
            throw new IllegalArgumentException("Tendência inválida: " + valor);
        }
    }

    private int idComp;
    private String nomeComp;
    private String descricaoComp;
    private String tendenciaComp;
    private int fkUsu;

    public Competencia() {}

    public Competencia(int idComp, String nomeComp, String descricaoComp, String tendenciaComp, int fkUsu) {
        this.idComp = idComp;
        this.nomeComp = nomeComp;
        this.descricaoComp = descricaoComp;
        this.tendenciaComp = tendenciaComp;
        this.fkUsu = fkUsu;
    }

    public int getIdComp() {
        return idComp;
    }

    public void setIdComp(int idComp) {
        this.idComp = idComp;
    }

    public String getNomeComp() {
        return nomeComp;
    }

    public void setNomeComp(String nomeComp) {
        this.nomeComp = nomeComp;
    }

    public String getDescricaoComp() {
        return descricaoComp;
    }

    public void setDescricaoComp(String descricaoComp) {
        this.descricaoComp = descricaoComp;
    }

    public String getTendenciaComp() {
        return tendenciaComp;
    }

    public void setTendenciaComp(String tendenciaComp) {
        this.tendenciaComp = tendenciaComp;
    }

    public int getFkUsu() {
        return fkUsu;
    }

    public void setFkUsu(int fkUsu) {
        this.fkUsu = fkUsu;
    }

    @Override
    public String toString() {
        return "Competencia{" +
                "idComp=" + idComp +
                ", nomeComp='" + nomeComp + '\'' +
                ", descricaoComp='" + descricaoComp + '\'' +
                ", tendenciaComp='" + tendenciaComp + '\'' +
                ", fkUsu=" + fkUsu +
                '}';
    }
}
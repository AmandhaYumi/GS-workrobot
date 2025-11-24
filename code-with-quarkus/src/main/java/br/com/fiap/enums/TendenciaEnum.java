package br.com.fiap.enums;

public enum TendenciaEnum {
    ALTA("Alta"),
    MEDIA("Média"),
    BAIXA("Baixa");

    private final String descricao;

    TendenciaEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getValor() {
        return descricao;
    }

    public static TendenciaEnum fromString(String valor) {
        for (TendenciaEnum t : TendenciaEnum.values()) {
            if (t.getDescricao().equalsIgnoreCase(valor)) {
                return t;
            }
        }
        throw new IllegalArgumentException("Tendência inválida: " + valor);
    }
}

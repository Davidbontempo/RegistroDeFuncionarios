public enum Cargo {
    GERENTE("Gerente", false, 0),
    COORDENADOR("Coordenador", true, 5),
    ANALISTA("Analista", true, 3),
    ASSISTENTE("Assistente", true, 3),
    ESTAGIARIO("Estagiário", false, 0);

    private final String descricao;
    private final boolean podeRegistrarPonto;
    private final int limiteHorasExtras;

    Cargo(String descricao, boolean podeRegistrarPonto, int limiteHorasExtras) {
        this.descricao = descricao;
        this.podeRegistrarPonto = podeRegistrarPonto;
        this.limiteHorasExtras = limiteHorasExtras;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean PodeRegistrarPonto() {
        return podeRegistrarPonto;
    }

    public int getLimiteHorasExtras() {
        return limiteHorasExtras;
    }

    @Override
    public String toString() {
        return descricao;
    }
}

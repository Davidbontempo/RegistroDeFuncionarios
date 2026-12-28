public enum Cargo {
    GERENTE("Gerente"),
    COORDENADOR("Coordenador"),
    ANALISTA("Analista"),
    ASSISTENTE("Assistente"),
    ESTAGIARIO("Estagiário");

    private final String descricao;

    Cargo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}

package entities.enums;

public enum PlaylistOutputs {
    ERRO_CRIAR("Erro ao criar a playlist"),
    ERRO_LER("Erro ao ler a playlist"),
    CRIAR("A playlist foi criada");

    private String retorno;

    PlaylistOutputs(String retorno) {
        this.retorno= retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}

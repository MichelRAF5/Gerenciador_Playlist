package entities.enums;

public enum SystemOutputs {
    INVALIDO("Opção inválida");

    private String retorno;

    SystemOutputs(String retorno) {
        this.retorno= retorno;
    }

    @Override
    public String toString() {
        return retorno;
    }
}

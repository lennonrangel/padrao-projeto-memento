package org.example;

public class ProdutoEstadoPromocional implements ProdutoEstado {

    private ProdutoEstadoPromocional() {}
    private static ProdutoEstadoPromocional instance = new ProdutoEstadoPromocional();
    public static ProdutoEstadoPromocional getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Promocional";
    }
}

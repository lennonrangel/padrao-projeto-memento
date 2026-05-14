package org.example;

public class ProdutoEstadoNormal implements ProdutoEstado {

    private ProdutoEstadoNormal() {}
    private static ProdutoEstadoNormal instance = new ProdutoEstadoNormal();
    public static ProdutoEstadoNormal getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Normal";
    }
}

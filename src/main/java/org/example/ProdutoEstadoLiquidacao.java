package org.example;

public class ProdutoEstadoLiquidacao implements ProdutoEstado {

    private ProdutoEstadoLiquidacao() {}
    private static ProdutoEstadoLiquidacao instance = new ProdutoEstadoLiquidacao();
    public static ProdutoEstadoLiquidacao getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Liquidacao";
    }
}

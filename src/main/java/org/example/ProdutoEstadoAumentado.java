package org.example;

public class ProdutoEstadoAumentado implements ProdutoEstado {

    private ProdutoEstadoAumentado() {}
    private static ProdutoEstadoAumentado instance = new ProdutoEstadoAumentado();
    public static ProdutoEstadoAumentado getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Aumentado";
    }
}

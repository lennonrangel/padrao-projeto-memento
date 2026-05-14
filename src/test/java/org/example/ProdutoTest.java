package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void deveArmazenarEstados() {
        Produto produto = new Produto();
        produto.setEstado(ProdutoEstadoNormal.getInstance());
        produto.setEstado(ProdutoEstadoPromocional.getInstance());
        assertEquals(2, produto.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Produto produto = new Produto();
        produto.setEstado(ProdutoEstadoNormal.getInstance());
        produto.setEstado(ProdutoEstadoPromocional.getInstance());
        produto.restauraEstado(0);
        assertEquals(ProdutoEstadoNormal.getInstance(), produto.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Produto produto = new Produto();
        produto.setEstado(ProdutoEstadoNormal.getInstance());
        produto.setEstado(ProdutoEstadoPromocional.getInstance());
        produto.setEstado(ProdutoEstadoAumentado.getInstance());
        produto.setEstado(ProdutoEstadoLiquidacao.getInstance());
        produto.restauraEstado(2);
        assertEquals(ProdutoEstadoAumentado.getInstance(), produto.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Produto produto = new Produto();
            produto.restauraEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Indice invalido", e.getMessage());
        }
    }
}

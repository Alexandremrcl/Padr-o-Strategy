package padroescomportamentais.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveCalcularFreteNormal() {
        Pedido pedido = new Pedido(100.0f);
        assertEquals(5.0f, pedido.calcularFrete(new FreteNormal()));
    }

    @Test
    void deveCalcularFreteExpresso() {
        Pedido pedido = new Pedido(100.0f);
        assertEquals(10.0f, pedido.calcularFrete(new FreteExpresso()));
    }

    @Test
    void deveCalcularFreteRetiradaLoja() {
        Pedido pedido = new Pedido(100.0f);
        assertEquals(0.0f, pedido.calcularFrete(new FreteRetiradaLoja()));
    }
}
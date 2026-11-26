package padroescomportamentais.strategy;

public class Pedido {

    private float valor;

    public Pedido(float valor) {
        this.valor = valor;
    }

    public float calcularFrete(IFrete frete) {
        return frete.calcular(this.valor);
    }
}
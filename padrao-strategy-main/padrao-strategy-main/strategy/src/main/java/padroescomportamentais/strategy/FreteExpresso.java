package padroescomportamentais.strategy;

public class FreteExpresso implements IFrete {

    @Override
    public float calcular(float valorPedido) {
        return valorPedido * 0.10f;
    }
}
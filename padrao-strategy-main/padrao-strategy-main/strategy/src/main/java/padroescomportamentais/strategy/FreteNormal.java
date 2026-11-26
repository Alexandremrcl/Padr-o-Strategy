package padroescomportamentais.strategy;

public class FreteNormal implements IFrete {

    @Override
    public float calcular(float valorPedido) {
        return valorPedido * 0.05f;
    }
}
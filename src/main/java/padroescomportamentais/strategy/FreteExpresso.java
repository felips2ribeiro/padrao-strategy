package padroescomportamentais.strategy;

public class FreteExpresso implements CalculoFrete {
    public float calcular(float peso) {
        return 30.0f + (peso * 5.0f);
    }
}

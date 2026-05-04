package padroescomportamentais.strategy;

public class FreteComum implements CalculoFrete {
    public float calcular(float peso) {
        return 10.0f + (peso * 2.0f);
    }
}

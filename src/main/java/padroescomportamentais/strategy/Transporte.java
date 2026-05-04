package padroescomportamentais.strategy;

public class Transporte {
    private float peso;

    public Transporte(float peso) {
        this.peso = peso;
    }

    public float calcularFrete(CalculoFrete calculo) {
        return calculo.calcular(this.peso);
    }
}

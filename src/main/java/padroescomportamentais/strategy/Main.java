package padroescomportamentais.strategy;

public class Main {
    public static void main(String[] args) {
        Transporte encomenda = new Transporte(5.0f); // 5kg

        System.out.println("--- Calculando Fretes para 5kg ---");
        System.out.println("Comum: R$ " + encomenda.calcularFrete(new FreteComum()));
        System.out.println("Expresso: R$ " + encomenda.calcularFrete(new FreteExpresso()));
        System.out.println("Grátis: R$ " + encomenda.calcularFrete(new FreteGratis()));
    }
}

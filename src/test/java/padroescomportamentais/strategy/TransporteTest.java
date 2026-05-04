package padroescomportamentais.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransporteTest {

    @Test
    void deveCalcularFreteComum() {
        Transporte transporte = new Transporte(10.0f);
        assertEquals(30.0f, transporte.calcularFrete(new FreteComum()));
    }

    @Test
    void deveCalcularFreteExpresso() {
        Transporte transporte = new Transporte(10.0f);
        assertEquals(80.0f, transporte.calcularFrete(new FreteExpresso()));
    }

    @Test
    void deveCalcularFreteGratis() {
        Transporte transporte = new Transporte(10.0f);
        assertEquals(0.0f, transporte.calcularFrete(new FreteGratis()));
    }
}

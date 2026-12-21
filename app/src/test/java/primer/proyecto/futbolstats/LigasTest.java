package primer.proyecto.futbolstats;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class LigasTest {

    @Test
    public void codigoDe_devuelveElCodigoDeCadaLiga() {
        assertEquals("PD", Ligas.codigoDe("España (LaLiga)"));
        assertEquals("PL", Ligas.codigoDe("Inglaterra (Premier League)"));
        assertEquals("SA", Ligas.codigoDe("Italia (Serie A)"));
        assertEquals("BL1", Ligas.codigoDe("Alemania (Bundesliga)"));
    }

    @Test
    public void codigoDe_devuelveNullSiLaLigaNoExiste() {
        assertNull(Ligas.codigoDe("Liga inexistente"));
    }

    @Test
    public void etiquetasYCodigosTienenLaMismaCantidad() {
        assertEquals(Ligas.ETIQUETAS.length, Ligas.CODIGOS.length);
    }
}
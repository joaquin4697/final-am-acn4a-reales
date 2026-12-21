package primer.proyecto.futbolstats;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MatchTest {

    private Match crear() {
        return new Match("Freiburg", "Stuttgart", 2, 1, "20 dic 2026",
                "Alemania (Bundesliga)", "urlLocal", "urlVisitante");
    }

    @Test
    public void guardaLosDatosDelPartido() {
        Match m = crear();
        assertEquals("Freiburg", m.getHomeTeam());
        assertEquals("Stuttgart", m.getAwayTeam());
        assertEquals(2, (int) m.getHomeScore());
        assertEquals(1, (int) m.getAwayScore());
        assertEquals("Alemania (Bundesliga)", m.getLeague());
    }

    @Test
    public void sePuedeSerializarYRecuperar() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(crear());
        }

        Match copia;
        try (ObjectInputStream in = new ObjectInputStream(
                new ByteArrayInputStream(bytes.toByteArray()))) {
            copia = (Match) in.readObject();
        }

        assertEquals("Freiburg", copia.getHomeTeam());
        assertEquals("urlVisitante", copia.getAwayLogoUrl());
    }
}
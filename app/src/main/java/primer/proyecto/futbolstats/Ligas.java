package primer.proyecto.futbolstats;

public class Ligas {

    public static final String TODAS = "Todas las Ligas";

    public static final String[] ETIQUETAS = {
            "España (LaLiga)",
            "Inglaterra (Premier League)",
            "Italia (Serie A)",
            "Alemania (Bundesliga)"
    };

    public static final String[] CODIGOS = {"PD", "PL", "SA", "BL1"};

    public static String codigoDe(String etiqueta) {
        for (int i = 0; i < ETIQUETAS.length; i++) {
            if (ETIQUETAS[i].equals(etiqueta)) {
                return CODIGOS[i];
            }
        }
        return null;
    }
}
package primer.proyecto.futbolstats;

import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

public class FootballApi {

    private static final String TOKEN = "31d7e08f734c472bb7fcb509d5470671";
    private static final String BASE = "https://api.football-data.org/v4/competitions/";
    private static final String CRESTS = "https://crests.football-data.org/";
    private static final int PARTIDOS_POR_LIGA = 5;

    private static RequestQueue cola;

    public interface Resultado<T> {
        void ok(T datos);

        void error(String mensaje);
    }

    public static class Fila {
        public final int posicion;
        public final String equipo;
        public final int jugados;
        public final int ganados;
        public final int empatados;
        public final int perdidos;
        public final int puntos;
        public final int diferencia;

        public Fila(int posicion, String equipo, int jugados, int ganados,
                    int empatados, int perdidos, int puntos, int diferencia) {
            this.posicion = posicion;
            this.equipo = equipo;
            this.jugados = jugados;
            this.ganados = ganados;
            this.empatados = empatados;
            this.perdidos = perdidos;
            this.puntos = puntos;
            this.diferencia = diferencia;
        }
    }

    private static RequestQueue cola(Context context) {
        if (cola == null) {
            cola = Volley.newRequestQueue(context.getApplicationContext());
        }
        return cola;
    }

    private static JsonObjectRequest pedir(String url, Resultado<JSONObject> destino) {
        return new JsonObjectRequest(Request.Method.GET, url, null,
                destino::ok,
                e -> destino.error(e.networkResponse != null
                        ? "Error " + e.networkResponse.statusCode
                        : "Sin conexión")) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("X-Auth-Token", TOKEN);
                return headers;
            }
        };
    }

    public static void partidos(Context context, String codigo, String etiquetaLiga,
                                Resultado<List<Match>> destino) {
        String url = BASE + codigo + "/matches?status=FINISHED";
        cola(context).add(pedir(url, new Resultado<JSONObject>() {
            @Override
            public void ok(JSONObject json) {
                try {
                    destino.ok(parsearPartidos(json.getJSONArray("matches"), etiquetaLiga));
                } catch (JSONException e) {
                    destino.error("Respuesta inválida");
                }
            }

            @Override
            public void error(String mensaje) {
                destino.error(mensaje);
            }
        }));
    }

    public static void tabla(Context context, String codigo, Resultado<List<Fila>> destino) {
        String url = BASE + codigo + "/standings";
        cola(context).add(pedir(url, new Resultado<JSONObject>() {
            @Override
            public void ok(JSONObject json) {
                try {
                    JSONArray tabla = json.getJSONArray("standings")
                            .getJSONObject(0).getJSONArray("table");
                    List<Fila> filas = new ArrayList<>();
                    for (int i = 0; i < tabla.length(); i++) {
                        JSONObject f = tabla.getJSONObject(i);
                        JSONObject equipo = f.getJSONObject("team");
                        filas.add(new Fila(
                                f.optInt("position"),
                                equipo.optString("shortName", equipo.optString("name")),
                                f.optInt("playedGames"),
                                f.optInt("won"),
                                f.optInt("draw"),
                                f.optInt("lost"),
                                f.optInt("points"),
                                f.optInt("goalDifference")
                        ));
                    }
                    destino.ok(filas);
                } catch (JSONException e) {
                    destino.error("Respuesta inválida");
                }
            }

            @Override
            public void error(String mensaje) {
                destino.error(mensaje);
            }
        }));
    }

    private static List<Match> parsearPartidos(JSONArray arr, String etiquetaLiga) throws JSONException {
        List<JSONObject> crudos = new ArrayList<>();
        for (int i = 0; i < arr.length(); i++) {
            crudos.add(arr.getJSONObject(i));
        }
        Collections.sort(crudos, (a, b) -> b.optString("utcDate").compareTo(a.optString("utcDate")));

        List<Match> lista = new ArrayList<>();
        for (int i = 0; i < crudos.size() && i < PARTIDOS_POR_LIGA; i++) {
            JSONObject m = crudos.get(i);
            JSONObject local = m.getJSONObject("homeTeam");
            JSONObject visita = m.getJSONObject("awayTeam");
            JSONObject total = m.getJSONObject("score").getJSONObject("fullTime");
            lista.add(new Match(
                    local.optString("shortName", local.optString("name")),
                    visita.optString("shortName", visita.optString("name")),
                    total.optInt("home", 0),
                    total.optInt("away", 0),
                    formatearFecha(m.optString("utcDate")),
                    etiquetaLiga,
                    CRESTS + local.optInt("id") + ".png",
                    CRESTS + visita.optInt("id") + ".png"
            ));
        }
        return lista;
    }

    private static String formatearFecha(String utc) {
        try {
            SimpleDateFormat entrada = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            entrada.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date fecha = entrada.parse(utc);
            return new SimpleDateFormat("dd MMM yyyy", new Locale("es", "AR")).format(fecha);
        } catch (Exception e) {
            return utc.length() >= 10 ? utc.substring(0, 10) : utc;
        }
    }
}
package primer.proyecto.futbolstats;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.HashMap;
import java.util.Map;

public class Favoritos {

    private static CollectionReference coleccion() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        return FirebaseFirestore.getInstance()
                .collection("users").document(uid).collection("favorites");
    }

    private static String idDe(Match m) {
        return (m.getLeague() + "_" + m.getHomeTeam() + "_" + m.getAwayTeam() + "_" + m.getDate())
                .replaceAll("[^A-Za-z0-9]", "_");
    }

    public static DocumentReference ref(Match m) {
        return coleccion().document(idDe(m));
    }

    public static Task<Void> guardar(Match m) {
        Map<String, Object> datos = new HashMap<>();
        datos.put("homeTeam", m.getHomeTeam());
        datos.put("awayTeam", m.getAwayTeam());
        datos.put("homeScore", m.getHomeScore());
        datos.put("awayScore", m.getAwayScore());
        datos.put("date", m.getDate());
        datos.put("league", m.getLeague());
        datos.put("homeLogoUrl", m.getHomeLogoUrl());
        datos.put("awayLogoUrl", m.getAwayLogoUrl());
        datos.put("savedAt", FieldValue.serverTimestamp());
        return ref(m).set(datos);
    }

    public static Task<Void> quitar(Match m) {
        return ref(m).delete();
    }

    public static Task<QuerySnapshot> listar() {
        return coleccion().orderBy("savedAt", Query.Direction.DESCENDING).get();
    }

    public static Match desdeDocumento(DocumentSnapshot d) {
        return new Match(
                d.getString("homeTeam"), d.getString("awayTeam"),
                entero(d.getLong("homeScore")), entero(d.getLong("awayScore")),
                d.getString("date"), d.getString("league"),
                d.getString("homeLogoUrl"), d.getString("awayLogoUrl"));
    }

    private static int entero(Long valor) {
        return valor == null ? 0 : valor.intValue();
    }
}
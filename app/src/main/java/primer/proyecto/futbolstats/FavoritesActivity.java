package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class FavoritesActivity extends AppCompatActivity {

    private LinearLayout containerFavorites;
    private TextView tvVacio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        containerFavorites = findViewById(R.id.containerFavorites);
        tvVacio = findViewById(R.id.tvVacio);
        findViewById(R.id.btnBackFavorites).setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargar();
    }

    private void cargar() {
        Favoritos.listar()
                .addOnSuccessListener(this::mostrar)
                .addOnFailureListener(e ->
                        Toast.makeText(this, R.string.favoritos_error_cargar, Toast.LENGTH_SHORT).show());
    }

    private void mostrar(QuerySnapshot snapshot) {
        containerFavorites.removeAllViews();
        tvVacio.setVisibility(snapshot.isEmpty() ? View.VISIBLE : View.GONE);

        for (DocumentSnapshot doc : snapshot.getDocuments()) {
            Match match = Favoritos.desdeDocumento(doc);
            String texto = getString(R.string.tarjeta_partido,
                    match.getHomeTeam(), match.getHomeScore(),
                    match.getAwayScore(), match.getAwayTeam(),
                    match.getLeague(), match.getDate());

            TextView card = Tarjetas.crear(this, texto, false);
            card.setOnClickListener(v -> {
                Intent intent = new Intent(FavoritesActivity.this, MatchDetailActivity.class);
                intent.putExtra("selectedMatch", match);
                startActivity(intent);
            });
            containerFavorites.addView(card);
        }
    }
}
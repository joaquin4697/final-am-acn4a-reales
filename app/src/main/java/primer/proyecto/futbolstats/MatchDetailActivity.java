package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class MatchDetailActivity extends AppCompatActivity {

    private boolean esFavorito;
    private Button btnFavorito;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match_detail);

        TextView tvTeams = findViewById(R.id.tvTeams);
        TextView tvLeagueInfo = findViewById(R.id.tvLeagueInfo);
        TextView tvDateInfo = findViewById(R.id.tvDateInfo);
        ImageView ivHomeLogo = findViewById(R.id.ivHomeLogo);
        ImageView ivAwayLogo = findViewById(R.id.ivAwayLogo);
        Button btnViewStandings = findViewById(R.id.btnViewStandings);
        Button btnBackToMain = findViewById(R.id.btnBackToMain);
        btnFavorito = findViewById(R.id.btnFavorito);

        Match match = (Match) getIntent().getSerializableExtra("selectedMatch");

        if (match != null) {
            tvTeams.setText(match.getHomeTeam() + " " + match.getHomeScore() +
                    " - " + match.getAwayScore() + " " + match.getAwayTeam());
            tvLeagueInfo.setText(getString(R.string.detalle_liga, match.getLeague()));
            tvDateInfo.setText(getString(R.string.detalle_fecha, match.getDate()));

            Glide.with(this)
                    .load(match.getHomeLogoUrl())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.stat_notify_error)
                    .into(ivHomeLogo);

            Glide.with(this)
                    .load(match.getAwayLogoUrl())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.stat_notify_error)
                    .into(ivAwayLogo);

            Favoritos.ref(match).get()
                    .addOnSuccessListener(doc -> mostrarEstado(doc.exists()));
            btnFavorito.setOnClickListener(v -> alternarFavorito(match));
        }

        btnBackToMain.setOnClickListener(v -> finish());

        btnViewStandings.setOnClickListener(v -> {
            Intent intent = new Intent(MatchDetailActivity.this, StandingsActivity.class);
            intent.putExtra("selectedMatch", match);
            startActivity(intent);
        });
    }

    private void mostrarEstado(boolean favorito) {
        esFavorito = favorito;
        btnFavorito.setText(favorito ? R.string.btn_quitar_favorito : R.string.btn_agregar_favorito);
    }

    private void alternarFavorito(Match match) {
        if (esFavorito) {
            Favoritos.quitar(match)
                    .addOnSuccessListener(v -> {
                        mostrarEstado(false);
                        Toast.makeText(this, R.string.favorito_quitado, Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, R.string.favorito_error, Toast.LENGTH_SHORT).show());
        } else {
            Favoritos.guardar(match)
                    .addOnSuccessListener(v -> {
                        mostrarEstado(true);
                        Toast.makeText(this, R.string.favorito_agregado, Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, R.string.favorito_error, Toast.LENGTH_SHORT).show());
        }
    }
}
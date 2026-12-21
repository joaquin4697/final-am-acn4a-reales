package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerMatches;
    private Spinner spLeagueFilter;
    private TextView tvEstado;
    private final List<Match> allMatches = new ArrayList<>();
    private int pendientes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        containerMatches = findViewById(R.id.containerMatches);
        spLeagueFilter = findViewById(R.id.spLeagueFilter);
        tvEstado = findViewById(R.id.tvEstado);

        configurarBotones();
        configurarSpinner();
        cargarPartidos();
    }

    private void configurarBotones() {
        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Toast.makeText(MainActivity.this, R.string.logout_ok, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ProfileActivity.class)));

        findViewById(R.id.btnFavorites).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FavoritesActivity.class)));
    }

    private void cargarPartidos() {
        allMatches.clear();
        pendientes = Ligas.CODIGOS.length;
        tvEstado.setText(R.string.main_cargando);
        tvEstado.setVisibility(View.VISIBLE);

        for (int i = 0; i < Ligas.CODIGOS.length; i++) {
            final String etiqueta = Ligas.ETIQUETAS[i];
            FootballApi.partidos(this, Ligas.CODIGOS[i], etiqueta, new FootballApi.Resultado<List<Match>>() {
                @Override
                public void ok(List<Match> datos) {
                    allMatches.addAll(datos);
                    terminarCarga();
                }

                @Override
                public void error(String mensaje) {
                    Toast.makeText(MainActivity.this,
                            getString(R.string.error_cargar_liga, etiqueta, mensaje),
                            Toast.LENGTH_LONG).show();
                    terminarCarga();
                }
            });
        }
    }

    private void terminarCarga() {
        pendientes--;
        if (pendientes == 0) {
            if (allMatches.isEmpty()) {
                tvEstado.setText(R.string.main_sin_partidos);
            } else {
                tvEstado.setVisibility(View.GONE);
            }
            filtrarPorLiga((String) spLeagueFilter.getSelectedItem());
        }
    }

    private void configurarSpinner() {
        List<String> ligas = new ArrayList<>();
        ligas.add(Ligas.TODAS);
        for (String etiqueta : Ligas.ETIQUETAS) {
            ligas.add(etiqueta);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, ligas);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spLeagueFilter.setAdapter(adapter);

        spLeagueFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filtrarPorLiga(ligas.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void filtrarPorLiga(String liga) {
        containerMatches.removeAllViews();

        for (Match match : allMatches) {
            if (liga.equals(Ligas.TODAS) || match.getLeague().equals(liga)) {
                String texto = getString(R.string.tarjeta_partido,
                        match.getHomeTeam(), match.getHomeScore(),
                        match.getAwayScore(), match.getAwayTeam(),
                        match.getLeague(), match.getDate());

                TextView card = Tarjetas.crear(this, texto, false);
                card.setOnClickListener(v -> {
                    Intent intent = new Intent(MainActivity.this, MatchDetailActivity.class);
                    intent.putExtra("selectedMatch", match);
                    startActivity(intent);
                });

                containerMatches.addView(card);
            }
        }
    }
}
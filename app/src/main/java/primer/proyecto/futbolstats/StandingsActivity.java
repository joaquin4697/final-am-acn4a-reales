package primer.proyecto.futbolstats;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class StandingsActivity extends AppCompatActivity {

    private LinearLayout containerStandings;
    private Match match;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_standings);

        containerStandings = findViewById(R.id.containerStandings);
        findViewById(R.id.btnBackToDetail).setOnClickListener(v -> finish());

        match = (Match) getIntent().getSerializableExtra("selectedMatch");
        String codigo = match == null ? null : Ligas.codigoDe(match.getLeague());
        if (codigo == null) {
            finish();
            return;
        }

        TextView tvTitle = findViewById(R.id.tvStandingsTitle);
        tvTitle.setText(getString(R.string.tabla_titulo, match.getLeague()));

        FootballApi.tabla(this, codigo, new FootballApi.Resultado<List<FootballApi.Fila>>() {
            @Override
            public void ok(List<FootballApi.Fila> datos) {
                mostrar(datos);
            }

            @Override
            public void error(String mensaje) {
                Toast.makeText(StandingsActivity.this, mensaje, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void mostrar(List<FootballApi.Fila> filas) {
        containerStandings.removeAllViews();

        for (FootballApi.Fila fila : filas) {
            String texto = getString(R.string.fila_tabla, fila.posicion, fila.equipo, fila.puntos,
                    fila.jugados, fila.ganados, fila.empatados, fila.perdidos, fila.diferencia);
            boolean esDelPartido = fila.equipo.equals(match.getHomeTeam())
                    || fila.equipo.equals(match.getAwayTeam());

            containerStandings.addView(Tarjetas.crear(this, texto, esDelPartido));
        }
    }
}
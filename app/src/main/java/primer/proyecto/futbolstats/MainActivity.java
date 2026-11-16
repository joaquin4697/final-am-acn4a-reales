package primer.proyecto.futbolstats;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerMatches;
    private Spinner spLeagueFilter;
    private List<Match> allMatches;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        containerMatches = findViewById(R.id.containerMatches);
        spLeagueFilter = findViewById(R.id.spLeagueFilter);

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        cargarPartidos();
        configurarSpinner();
    }

    private void cargarPartidos() {
        allMatches = new ArrayList<>();
        allMatches.add(new Match(
                "Real Madrid", "Barcelona", 2, 1, "24 Sep 2026", "España (LaLiga)",
                "http://crests.football-data.org/86.png",
                "http://crests.football-data.org/81.png"
        ));
        allMatches.add(new Match(
                "Manchester City", "Liverpool", 3, 3, "20 Sep 2026", "Inglaterra (Premier League)",
                "http://crests.football-data.org/65.png",
                "http://crests.football-data.org/64.png"
        ));
        allMatches.add(new Match(
                "Inter Milan", "AC Milan", 1, 0, "22 Sep 2026", "Italia (Serie A)",
                "http://crests.football-data.org/108.png",
                "http://crests.football-data.org/98.png"
        ));
        allMatches.add(new Match(
                "Boca Juniors", "River Plate", 2, 0, "25 Sep 2026", "Argentina (Liga Profesional)",
                "http://media.api-sports.io/football/teams/451.png",
                "http://media.api-sports.io/football/teams/435.png"
        ));
        allMatches.add(new Match(
                "Flamengo", "Palmeiras", 1, 1, "21 Sep 2026", "Brasil (Brasileirão)",
                "http://crests.football-data.org/1783.png",
                "http://crests.football-data.org/1769.png"
        ));
    }

    private void configurarSpinner() {
        String[] ligas = {"Todas las Ligas", "España (LaLiga)", "Inglaterra (Premier League)", "Italia (Serie A)", "Argentina (Liga Profesional)", "Brasil (Brasileirão)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, ligas);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spLeagueFilter.setAdapter(adapter);

        spLeagueFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filtrarPorLiga(ligas[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void filtrarPorLiga(String liga) {
        containerMatches.removeAllViews();

        for (Match match : allMatches) {
            if (liga.equals("Todas las Ligas") || match.getLeague().equals(liga)) {
                TextView card = new TextView(this);
                String title = match.getHomeTeam() + " " + match.getHomeScore() + " - " +
                        match.getAwayScore() + " " + match.getAwayTeam() +
                        "\nLiga: " + match.getLeague() + " | Fecha: " + match.getDate();

                card.setText(title);
                card.setTextColor(Color.WHITE);
                card.setTextSize(15f);
                card.setPadding(32, 24, 32, 24);
                card.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg));

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 20);
                card.setLayoutParams(params);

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
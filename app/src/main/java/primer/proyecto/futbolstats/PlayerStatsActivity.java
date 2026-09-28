package primer.proyecto.futbolstats;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class PlayerStatsActivity extends AppCompatActivity {

    private LinearLayout containerPlayers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_stats);

        containerPlayers = findViewById(R.id.containerPlayers);

        Match match = (Match) getIntent().getSerializableExtra("selectedMatch");

        if (match != null) {
            cargarJugadoresSegunPartido(match.getHomeTeam());
        }
    }

    private void cargarJugadoresSegunPartido(String homeTeam) {
        containerPlayers.removeAllViews();

        if (homeTeam.equalsIgnoreCase("Real Madrid")) {
            agregarJugador("Vinícius Jr. (Real Madrid)", "⚽ 1 Gol  |  🅰️ 1 Asistencia  |  🎯 85% Pases");
            agregarJugador("Robert Lewandowski (Barcelona)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 78% Pases");
        } else if (homeTeam.equalsIgnoreCase("Manchester City")) {
            agregarJugador("Erling Haaland (Man. City)", "⚽ 2 Goles  |  🅰️ 0 Asistencias  |  🎯 75% Pases");
            agregarJugador("Mohamed Salah (Liverpool)", "⚽ 2 Goles  |  🅰️ 1 Asistencia  |  🎯 82% Pases");
        } else if (homeTeam.equalsIgnoreCase("Inter Milan")) {
            agregarJugador("Lautaro Martínez (Inter)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 81% Pases");
            agregarJugador("Rafael Leão (Milan)", "⚽ 0 Goles  |  🅰️ 0 Asistencias  |  🎯 79% Pases");
        } else if (homeTeam.equalsIgnoreCase("Boca Juniors")) {
            agregarJugador("Edinson Cavani (Boca)", "⚽ 2 Goles  |  🅰️ 0 Asistencias  |  🎯 83% Pases");
            agregarJugador("Franco Armani (River)", "🧤 4 Atajadas  |  🎯 68% Pases");
        } else if (homeTeam.equalsIgnoreCase("Flamengo")) {
            agregarJugador("Pedro (Flamengo)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 80% Pases");
            agregarJugador("Endrick (Palmeiras)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 84% Pases");
        }
    }

    private void agregarJugador(String nombre, String stats) {
        TextView card = new TextView(this);
        card.setText(nombre + "\n" + stats);
        card.setTextColor(Color.WHITE);
        card.setTextSize(15f);
        card.setPadding(32, 24, 32, 24);
        card.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        card.setLayoutParams(params);

        containerPlayers.addView(card);
    }
}
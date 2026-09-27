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
        containerPlayers.removeAllViews(); // Limpia vistas anteriores

        if (homeTeam.equalsIgnoreCase("Real Madrid")) {
            agregarJugador("Vinícius Jr. (Real Madrid)", "⚽ 1 Gol  |  🅰️ 1 Asistencia  |  🎯 85% Pases");
            agregarJugador("Jude Bellingham (Real Madrid)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 91% Pases");
            agregarJugador("Robert Lewandowski (Barcelona)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 78% Pases");
            agregarJugador("Lamine Yamal (Barcelona)", "⚽ 0 Goles  |  🅰️ 1 Asistencia  |  🎯 88% Pases");
        } else if (homeTeam.equalsIgnoreCase("Manchester City")) {
            agregarJugador("Erling Haaland (Man. City)", "⚽ 2 Goles  |  🅰️ 0 Asistencias  |  🎯 75% Pases");
            agregarJugador("Kevin De Bruyne (Man. City)", "⚽ 1 Gol  |  🅰️ 2 Asistencias  |  🎯 93% Pases");
            agregarJugador("Mohamed Salah (Liverpool)", "⚽ 2 Goles  |  🅰️ 1 Asistencia  |  🎯 82% Pases");
            agregarJugador("Luis Díaz (Liverpool)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 80% Pases");
        } else if (homeTeam.equalsIgnoreCase("Bayern München")) {
            agregarJugador("Harry Kane (Bayern)", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 84% Pases");
            agregarJugador("Jamal Musiala (Bayern)", "⚽ 0 Goles  |  🅰️ 1 Asistencia  |  🎯 89% Pases");
            agregarJugador("Serhou Guirassy (Dortmund)", "⚽ 0 Goles  |  🅰️ 0 Asistencias  |  🎯 70% Pases");
            agregarJugador("Julian Brandt (Dortmund)", "⚽ 0 Goles  |  🅰️ 0 Asistencias  |  🎯 81% Pases");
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
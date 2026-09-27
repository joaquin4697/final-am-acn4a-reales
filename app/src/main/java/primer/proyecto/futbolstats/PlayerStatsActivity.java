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

        agregarJugador("Vinícius Jr.", "⚽ 1 Gol  |  🅰️ 1 Asistencia  |  🎯 85% Pases");
        agregarJugador("Jude Bellingham", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 91% Pases");
        agregarJugador("Robert Lewandowski", "⚽ 1 Gol  |  🅰️ 0 Asistencias  |  🎯 78% Pases");
        agregarJugador("Lamine Yamal", "⚽ 0 Goles  |  🅰️ 1 Asistencia  |  🎯 88% Pases");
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
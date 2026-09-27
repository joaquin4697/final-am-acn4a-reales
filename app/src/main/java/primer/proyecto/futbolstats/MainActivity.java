package primer.proyecto.futbolstats;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerMatches;
    private List<Match> matchList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        containerMatches = findViewById(R.id.containerMatches);

        cargarPartidos();
        mostrarPartidos();
    }

    private void cargarPartidos() {
        matchList = new ArrayList<>();
        matchList.add(new Match("Real Madrid", "Barcelona", 2, 1, "24 Sep 2026"));
        matchList.add(new Match("Manchester City", "Liverpool", 3, 3, "20 Sep 2026"));
        matchList.add(new Match("Bayern München", "Dortmund", 1, 0, "18 Sep 2026"));
    }

    private void mostrarPartidos() {
        for (Match match : matchList) {
            TextView card = new TextView(this);
            String title = match.getHomeTeam() + " " + match.getHomeScore() + " - " +
                    match.getAwayScore() + " " + match.getAwayTeam() + "\nFecha: " + match.getDate();

            card.setText(title);
            card.setTextColor(Color.WHITE);
            card.setTextSize(16f);
            card.setPadding(32, 24, 32, 24);
            card.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 20);
            card.setLayoutParams(params);

            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, MatchDetailActivity.class);
                    intent.putExtra("selectedMatch", match);
                    startActivity(intent);
                }
            });

            containerMatches.addView(card);
        }
    }
}
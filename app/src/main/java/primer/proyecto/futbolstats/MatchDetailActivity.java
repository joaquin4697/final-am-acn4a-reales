package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MatchDetailActivity extends AppCompatActivity {

    private TextView tvTeams;
    private Button btnViewPlayers;
    private Button btnBackToMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match_detail);

        tvTeams = findViewById(R.id.tvTeams);
        btnViewPlayers = findViewById(R.id.btnViewPlayers);
        btnBackToMain = findViewById(R.id.btnBackToMain);

        Match match = (Match) getIntent().getSerializableExtra("selectedMatch");

        if (match != null) {
            String title = match.getHomeTeam() + " " + match.getHomeScore() +
                    " - " + match.getAwayScore() + " " + match.getAwayTeam();
            tvTeams.setText(title);
        }

        // Acción para volver a MainActivity
        btnBackToMain.setOnClickListener(v -> finish());

        // Acción para ver jugadores
        btnViewPlayers.setOnClickListener(v -> {
            Intent intent = new Intent(MatchDetailActivity.this, PlayerStatsActivity.class);
            intent.putExtra("selectedMatch", match);
            startActivity(intent);
        });
    }
}
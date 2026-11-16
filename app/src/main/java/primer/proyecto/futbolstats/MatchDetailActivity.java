package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class MatchDetailActivity extends AppCompatActivity {

    private TextView tvTeams;
    private ImageView ivHomeLogo;
    private ImageView ivAwayLogo;
    private Button btnViewPlayers;
    private Button btnBackToMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match_detail);

        tvTeams = findViewById(R.id.tvTeams);
        ivHomeLogo = findViewById(R.id.ivHomeLogo);
        ivAwayLogo = findViewById(R.id.ivAwayLogo);
        btnViewPlayers = findViewById(R.id.btnViewPlayers);
        btnBackToMain = findViewById(R.id.btnBackToMain);

        Match match = (Match) getIntent().getSerializableExtra("selectedMatch");

        if (match != null) {
            String title = match.getHomeTeam() + " " + match.getHomeScore() +
                    " - " + match.getAwayScore() + " " + match.getAwayTeam();
            tvTeams.setText(title);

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
        }

        btnBackToMain.setOnClickListener(v -> finish());

        btnViewPlayers.setOnClickListener(v -> {
            Intent intent = new Intent(MatchDetailActivity.this, PlayerStatsActivity.class);
            intent.putExtra("selectedMatch", match);
            startActivity(intent);
        });
    }
}
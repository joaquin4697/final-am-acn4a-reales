package primer.proyecto.futbolstats;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerEvents;
    private Button btnAddEvent;
    private int minuteCounter = 15;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        btnAddEvent = findViewById(R.id.btnAddEvent);
        containerEvents = findViewById(R.id.containerEvents);


        btnAddEvent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarIncidenciaDinamica();
            }
        });
    }


    private void agregarIncidenciaDinamica() {
        TextView newEvent = new TextView(this);

        newEvent.setText("⚽ Minuto " + minuteCounter + "': ¡Gol o incidencia registrada!");
        newEvent.setTextSize(16f);
        newEvent.setTextColor(Color.DKGRAY);
        newEvent.setPadding(12, 12, 12, 12);


        containerEvents.addView(newEvent);

        minuteCounter += 10;
    }
}
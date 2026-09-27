package primer.proyecto.futbolstats;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerEvents;
    private Button btnAddEvent;
    private EditText etMinute;
    private Spinner spEventType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAddEvent = findViewById(R.id.btnAddEvent);
        containerEvents = findViewById(R.id.containerEvents);
        etMinute = findViewById(R.id.etMinute);
        spEventType = findViewById(R.id.spEventType);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.event_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEventType.setAdapter(adapter);

        btnAddEvent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarIncidenciaDinamica();
            }
        });
    }

    private void agregarIncidenciaDinamica() {
        String minuteText = etMinute.getText().toString().trim();

        if (minuteText.isEmpty()) {
            etMinute.setError("Ingresa el minuto");
            return;
        }

        int minute = Integer.parseInt(minuteText);
        if (minute < 0 || minute > 120) {
            etMinute.setError("Minuto entre 0 y 120");
            return;
        }

        String selectedEvent = spEventType.getSelectedItem().toString();

        TextView cardView = new TextView(this);
        cardView.setText("Minuto " + minuteText + "'  |  " + selectedEvent);
        cardView.setTextColor(Color.WHITE);
        cardView.setTextSize(15f);
        cardView.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        cardView.setLayoutParams(params);

        cardView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                containerEvents.removeView(v);
                Toast.makeText(MainActivity.this, "Incidencia eliminada", Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        containerEvents.addView(cardView, 0);
        etMinute.setText("");
    }
}
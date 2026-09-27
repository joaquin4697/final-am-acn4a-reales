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
            Toast.makeText(this, "Por favor ingresa un minuto", Toast.LENGTH_SHORT).show();
            return;
        }

        String selectedEvent = spEventType.getSelectedItem().toString();


        TextView newEvent = new TextView(this);
        newEvent.setText("Minuto " + minuteText + "': " + selectedEvent);
        newEvent.setTextSize(16f);
        newEvent.setTextColor(Color.DKGRAY);
        newEvent.setPadding(16, 16, 16, 16);

        containerEvents.addView(newEvent, 0);
        etMinute.setText("");
    }
}
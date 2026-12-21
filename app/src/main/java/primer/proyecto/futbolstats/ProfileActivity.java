package primer.proyecto.futbolstats;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

public class ProfileActivity extends AppCompatActivity {

    private FirebaseUser user;
    private DocumentReference perfilRef;
    private EditText etNombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            finish();
            return;
        }

        perfilRef = FirebaseFirestore.getInstance().collection("users").document(user.getUid());
        etNombre = findViewById(R.id.etNombrePerfil);

        TextView tvEmail = findViewById(R.id.tvEmailPerfil);
        tvEmail.setText(getString(R.string.perfil_email, user.getEmail()));

        findViewById(R.id.btnVolverPerfil).setOnClickListener(v -> finish());
        findViewById(R.id.btnGuardarPerfil).setOnClickListener(v -> guardar());

        cargar();
    }

    private void cargar() {
        perfilRef.get()
                .addOnSuccessListener(doc -> {
                    String nombre = doc.exists() ? doc.getString("nombre") : user.getDisplayName();
                    etNombre.setText(nombre);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, R.string.perfil_error_cargar, Toast.LENGTH_SHORT).show());
    }

    private void guardar() {
        String nombre = etNombre.getText().toString().trim();
        if (nombre.isEmpty()) {
            Toast.makeText(this, R.string.perfil_error_nombre, Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("nombre", nombre);
        datos.put("email", user.getEmail());

        perfilRef.set(datos, SetOptions.merge())
                .addOnSuccessListener(v ->
                        Toast.makeText(this, R.string.perfil_guardado, Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(this, R.string.perfil_error_guardar, Toast.LENGTH_SHORT).show());
    }
}
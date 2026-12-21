package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private FirebaseAuth auth;
    private EditText etNombre, etEmail, etPassword, etRepetir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        auth = FirebaseAuth.getInstance();
        etNombre = findViewById(R.id.etNombre);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etRepetir = findViewById(R.id.etRepetir);

        findViewById(R.id.btnCrear).setOnClickListener(v -> crearCuenta());
        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());
    }

    private String texto(EditText et) {
        return et.getText().toString().trim();
    }

    private void crearCuenta() {
        String nombre = texto(etNombre);
        String email = texto(etEmail);
        String pass = etPassword.getText().toString();
        String repetir = etRepetir.getText().toString();

        if (nombre.isEmpty() || email.isEmpty() || pass.isEmpty() || repetir.isEmpty()) {
            mostrar(R.string.registro_error_campos);
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            mostrar(R.string.registro_error_email);
            return;
        }
        if (pass.length() < 6) {
            mostrar(R.string.registro_error_largo);
            return;
        }
        if (!pass.equals(repetir)) {
            mostrar(R.string.registro_error_coinciden);
            return;
        }

        auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener(resultado -> {
                    FirebaseUser user = resultado.getUser();
                    if (user == null) {
                        irAMain();
                        return;
                    }

                    Map<String, Object> perfil = new HashMap<>();
                    perfil.put("nombre", nombre);
                    perfil.put("email", email);
                    perfil.put("creado", FieldValue.serverTimestamp());
                    FirebaseFirestore.getInstance().collection("users")
                            .document(user.getUid()).set(perfil);

                    UserProfileChangeRequest cambios = new UserProfileChangeRequest.Builder()
                            .setDisplayName(nombre)
                            .build();
                    user.updateProfile(cambios).addOnCompleteListener(t -> {
                        Toast.makeText(this, R.string.registro_ok, Toast.LENGTH_SHORT).show();
                        irAMain();
                    });
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show());
    }

    private void mostrar(int mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }

    private void irAMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
package primer.proyecto.futbolstats;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth auth;
    private EditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        auth = FirebaseAuth.getInstance();

        if (auth.getCurrentUser() != null) {
            irAMain();
            return;
        }

        setContentView(R.layout.activity_login);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegistro = findViewById(R.id.btnRegistro);

        btnLogin.setOnClickListener(v -> {
            if (camposValidos()) {
                auth.signInWithEmailAndPassword(texto(etEmail), texto(etPassword))
                        .addOnSuccessListener(r -> {
                            Toast.makeText(this, R.string.login_ok, Toast.LENGTH_SHORT).show();
                            irAMain();
                        })
                        .addOnFailureListener(e ->
                                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });

        btnRegistro.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private String texto(EditText et) {
        return et.getText().toString().trim();
    }

    private boolean camposValidos() {
        if (texto(etEmail).isEmpty() || texto(etPassword).isEmpty()) {
            Toast.makeText(this, R.string.login_error_campos, Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void irAMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
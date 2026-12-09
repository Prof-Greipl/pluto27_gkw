package de.hawlandshut.pluto27_gkw;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class CreateAccountActivity extends AppCompatActivity
implements View.OnClickListener {
    private static final String TAG= "xxx MainActivity";

    EditText mEditTextEmail;
    EditText mEditTextPassword;
    EditText mEditTextPasswordRepeat;
    Button mButtonCreateAccount;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mEditTextEmail = findViewById(R.id.createAccountEmail);
        mEditTextPassword = findViewById(R.id.createAccountPassword);
        mEditTextPasswordRepeat = findViewById(R.id.createAccountPasswordRepeat);
        mButtonCreateAccount = findViewById(R.id.createAccountButtonCreateAccount);

        mEditTextEmail.setText("fhgreipl@gmail.com");
        mEditTextPassword.setText("123456");
        mEditTextPasswordRepeat.setText("123456");

        mButtonCreateAccount.setOnClickListener(this);

        // Back Arrow einrichten.
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

        mAuth = FirebaseAuth.getInstance();
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
        if (i==R.id.createAccountButtonCreateAccount){
            doCreateAccount();
        }
    }

    private void doCreateAccount() {
        String email = mEditTextEmail.getText().toString(); // Hole E-Mail aus dem Eingabefeld
        String password = mEditTextPassword.getText().toString(); // Hole Passwort aus dem Eingabefeld
        String passwordRepeat = mEditTextPasswordRepeat.getText().toString(); // Hole Passwort aus dem Eingabefeld
        // TODO Validierung: DO passwords match!
        if (password.isEmpty() || passwordRepeat.isEmpty() ||  password.length() < 6){
            Toast.makeText(this, "Password missing, not matching or too short", Toast.LENGTH_SHORT).show();
            return;
        }


        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Sign in success, update UI with the signed-in user's information
                        Toast.makeText(getApplicationContext(), "User created",
                                Toast.LENGTH_LONG).show();
                        Log.d(TAG, "createUserWithEmail:success");
                        finish();
                    }
                    else {
                        // If sign in fails, display a message to the user.
                        Log.w(TAG, "createUserWithEmail:failure", task.getException());
                        Toast.makeText(getApplicationContext(), "User Creation failed",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
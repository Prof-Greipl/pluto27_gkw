package de.hawlandshut.pluto27_gkw;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


public class ManageAccountActivity extends AppCompatActivity
implements View.OnClickListener {

    private static final String TAG= "xxx ManageAccountActivity";

    TextView mTextViewEmail;
    TextView mTextViewEmailVerified;
    TextView mTextViewTechnicalId;
    Button mButtonSignOut;
    Button mButtonSendActivationMail;

    EditText mEditTextPassword;
    Button mButtonDelete;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mTextViewEmail = findViewById(R.id.manageAccountEmail);
        mTextViewEmailVerified = findViewById(R.id.manageAccountEmailVerified);
        mTextViewTechnicalId = findViewById(R.id.manageAccountTechnicalId);
        mButtonSignOut = findViewById(R.id.manageAccountSignOut);
        mButtonSendActivationMail = findViewById(R.id.manageAccountSendActivationMail);
        mEditTextPassword = findViewById(R.id.manageAccountPassword);
        mButtonDelete = findViewById(R.id.manageAccountButtonDelete);

        mButtonSignOut.setOnClickListener(this);
        mButtonSendActivationMail.setOnClickListener(this);
        mButtonDelete.setOnClickListener(this);

        // Text im oberen Teil setzen
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            mTextViewTechnicalId.setText("Technical ID: " + user.getUid());
            mTextViewEmail.setText("E-Mail: " + user.getEmail());
            mTextViewEmailVerified.setText("Verified: " + user.isEmailVerified());
        }

        // Back Arrow einrichten.
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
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

        if (i == R.id.manageAccountSignOut){
            mAuth.signOut();
            Toast.makeText(getApplicationContext(), "User signed out", Toast.LENGTH_LONG).show();
            finish();
        }
        if (i == R.id.manageAccountSendActivationMail){
            doSendActivationMail();
        }
        if (i == R.id.manageAccountButtonDelete){
            doDelete();
        }
    }

    private void doDelete() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) {
            Toast.makeText(getApplicationContext(), "Delete not possible - sign in first", Toast.LENGTH_LONG).show();
            return;
        }

        user.delete().addOnCompleteListener(
                this, task -> {
                    if (task.isSuccessful()) {
                        // Sign in success, update UI with the signed-in user's information
                        Toast.makeText(getApplicationContext(), "User deleted", Toast.LENGTH_LONG).show();
                        finish();
                    } else {
                        // If sign in fails, display a message to the user.
                        Log.w(TAG, "User deletion failed", task.getException());
                        Toast.makeText(getApplicationContext(), "User deletion failed: " + task.getException(), Toast.LENGTH_LONG).show();
                    }
                });
    }


    private void doSendActivationMail() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) {
            Toast.makeText(getApplicationContext(), "Verification mail not possible - sign in first",
                    Toast.LENGTH_LONG).show();
            return;
        }

        user.sendEmailVerification().addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Sign in success, update UI with the signed-in user's information
                        Toast.makeText(getApplicationContext(), "Verification mail sent", Toast.LENGTH_LONG).show();
                        Log.d(TAG, "Verification mail sent");
                    } else {
                        // If sign in fails, display a message to the user.
                        Log.w(TAG, "Verification mail failed", task.getException());
                        Toast.makeText(getApplicationContext(), "Verification mail failed", Toast.LENGTH_LONG).show();
                    }
                }
        );

    }


}
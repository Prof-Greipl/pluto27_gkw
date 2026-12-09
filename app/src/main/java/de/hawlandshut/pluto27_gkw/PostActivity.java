package de.hawlandshut.pluto27_gkw;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class PostActivity extends AppCompatActivity implements View.OnClickListener {
    private static String TAG = "xxx PostActivity";

    EditText mEditTextTitle;
    EditText mEditTextBody;
    Button mButtonPost;

    FirebaseAuth mAuth;
    FirebaseFirestore mDB;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_post);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        mEditTextBody = findViewById(R.id.postEditTextText);
        mEditTextTitle = findViewById(R.id.postEditTextTitle);
        mButtonPost = findViewById(R.id.postButtonPost);

        mButtonPost.setOnClickListener(this);

        // Back Arrow einrichten.
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

        mAuth = FirebaseAuth.getInstance();
        mDB = FirebaseFirestore.getInstance();

    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
        if (i == R.id.postButtonPost) {
            FirebaseUser user = mAuth.getCurrentUser();
            if (user == null) {
                Toast.makeText(getApplicationContext(), "Post not possible - sign in first", Toast.LENGTH_LONG).show();
                return;
            }
            String title = mEditTextTitle.getText().toString();
            String body = mEditTextBody.getText().toString();
            if (title.isEmpty() || body.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Title or body missing", Toast.LENGTH_LONG).show();
                return;
            }

            Map<String, Object> postMap = new HashMap<>();
            postMap.put("uid", user.getUid());
            postMap.put("title", title);
            postMap.put("body", body);
            postMap.put("createdAt", FieldValue.serverTimestamp());

            mDB.collection("posts").add(postMap).addOnCompleteListener(
                    this, task -> {
                        if (task.isSuccessful()) {
                            // Sign in success, update UI with the signed-in user's information
                            Toast.makeText(getApplicationContext(), "Post created", Toast.LENGTH_LONG).show();
                            // finish();
                        } else {
                            // If sign in fails, display a message to the user.
                            Toast.makeText(getApplicationContext(), "Post creation failed", Toast.LENGTH_LONG).show();
                        }
                    });



        }
    }
}
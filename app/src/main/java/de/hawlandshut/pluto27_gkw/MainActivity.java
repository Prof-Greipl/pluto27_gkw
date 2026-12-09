package de.hawlandshut.pluto27_gkw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;

import de.hawlandshut.pluto27_gkw.model.Post;
import de.hawlandshut.pluto27_gkw.test.Testdata;

public class MainActivity extends AppCompatActivity {
    private static final String TAG= "xxx MainActivity";
    RecyclerView mRecyclerView;
    CustomAdapter mAdapter;


    FirebaseAuth mAuth;
    // TODO: Hier rausnehmen
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d(TAG, "onCreate");
        Toast.makeText(getApplicationContext(), "App started", Toast.LENGTH_LONG).show();

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // TODO: Testdaten erzeugen; remove later
        ArrayList<Post> postList = Testdata.createPostList(100);

        // Manage Recycler View and Adapter
        // Manage the adapter with testdata
        mAdapter = new CustomAdapter();
        mAdapter.mPostList = postList; // Adapter Zugriff auf meine Posts geben.

        mRecyclerView = (RecyclerView) findViewById( R.id.recycler_view);
        mRecyclerView.setLayoutManager( new LinearLayoutManager( this ));
        mRecyclerView.setAdapter( mAdapter );
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.mainMenuPost) {
            Intent intent = new Intent(this, PostActivity.class);
            startActivity(intent);
        }

        if (item.getItemId() == R.id.mainMenuManageAccount) {
            Intent intent = new Intent(this, ManageAccountActivity.class);
            startActivity(intent);
        }

        return true;
    }

    @Override
    protected void onStart() {
        super.onStart();
        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) {
            Intent intent = new Intent(this, SignInActivity.class);
            startActivity( intent );
        }
        Log.d(TAG, "onStart");
    }


}
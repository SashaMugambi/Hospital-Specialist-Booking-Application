package com.example.metrocareapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;  // Import Handler class
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        // Handler to delay the transition to the next screen (Signup) after 20 seconds
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // After 20 seconds, start the signup activity
                Intent intent = new Intent(MainActivity.this, loginpage.class);
                startActivity(intent);
                // Optional: Finish MainActivity so the user can't return to it
                finish();
            }
        }, 2000);  // 2000 milliseconds = 20 seconds
    }
}


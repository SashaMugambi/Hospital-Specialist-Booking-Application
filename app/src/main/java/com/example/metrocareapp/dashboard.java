package com.example.metrocareapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class dashboard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);  // Set your layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Setting up onClickListeners for the CardViews
        CardView cardview;
        cardview = findViewById(R.id.card1);
        cardview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(dashboard.this, physician.class);
                startActivity(intent1);
            }
        });

        cardview = findViewById(R.id.card2);
        cardview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(dashboard.this, dental.class);
                startActivity(intent1);
            }
        });

        cardview = findViewById(R.id.card3);
        cardview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(dashboard.this, physiotherapy.class);
                startActivity(intent1);
            }
        });

        cardview = findViewById(R.id.card4);
        cardview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(dashboard.this, gynacology.class);
                startActivity(intent1);
            }
        });

        cardview = findViewById(R.id.card_dermatology);
        cardview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(dashboard.this, dermatology.class);
                startActivity(intent1);
            }
        });

        cardview = findViewById(R.id.card_orthopedic);
        cardview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(dashboard.this, orthopedic.class);
                startActivity(intent1);
            }
        });
    }

    // Inflating the options menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.optionsmenu, menu);  // Inflate the menu resource
        return true;
    }

    // Handling the actions when an item is selected in the options menu
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.Home) {
            startActivity(new Intent(this, dashboard.class));  // Navigate to Dashboard
            return true;
        } else if (id == R.id.bookingsummary) {
            startActivity(new Intent(this, signup.class));  // Navigate to Signup page
            return true;
        } else if (id == R.id.signout) {
            startActivity(new Intent(this, loginpage.class));  // Navigate to Login page
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}


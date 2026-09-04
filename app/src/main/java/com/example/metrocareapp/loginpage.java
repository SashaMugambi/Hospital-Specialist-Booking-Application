package com.example.metrocareapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class loginpage extends AppCompatActivity {

    private EditText emailLogin, passwordLogin;
    private Button loginButton;
    private ProgressBar progressbarLogin;
    private FirebaseAuth LoginAuth;
    private TextView forgotPasswordTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginpage);

        // Initialize views
        emailLogin = findViewById(R.id.textUsername);
        passwordLogin = findViewById(R.id.textPassword);
        progressbarLogin = findViewById(R.id.progressbarLogin);
        loginButton = findViewById(R.id.loginbtn);
        forgotPasswordTextView = findViewById(R.id.forgotpassword);

        // Initialize FirebaseAuth instance
        LoginAuth = FirebaseAuth.getInstance();

        // Set up the login button click listener
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginUser();
            }
        });

        // Set up the "Forgot Password?" click listener
        forgotPasswordTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the SignupActivity when the "Forgot Password?" text is clicked
                Intent intent = new Intent(loginpage.this, signup.class);  // Ensure you have a signup activity or reset password activity
                startActivity(intent);
            }
        });
    }

    private void loginUser() {
        progressbarLogin.setVisibility(View.VISIBLE); // Show progress bar

        String email = emailLogin.getText().toString().trim();
        String password = passwordLogin.getText().toString().trim();

        // Check if the email or password is empty
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter your email.", Toast.LENGTH_SHORT).show();
            progressbarLogin.setVisibility(View.GONE); // Hide progress bar
            return;
        }

        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter your password.", Toast.LENGTH_SHORT).show();
            progressbarLogin.setVisibility(View.GONE); // Hide progress bar
            return;
        }

        // Attempt to sign in using Firebase Authentication
        LoginAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(Task<AuthResult> task) {
                if (task.isSuccessful()) {
                    // Successful login, navigate to the dashboard
                    Toast.makeText(loginpage.this, "Login Successful", Toast.LENGTH_SHORT).show();
                    progressbarLogin.setVisibility(View.GONE); // Hide progress bar

                    // Navigate to the dashboard activity
                    Intent intent = new Intent(loginpage.this, dashboard.class);  // Ensure you have a dashboard activity
                    startActivity(intent);
                    finish();  // Close the login page after successful login (optional)
                } else {
                    // Failed login attempt
                    String errorMessage = task.getException() != null ? task.getException().getMessage() : "Unknown error";
                    Toast.makeText(loginpage.this, "Login Failed: " + errorMessage, Toast.LENGTH_LONG).show();
                    Log.d("ErrorOne", "onComplete: " + errorMessage);
                    progressbarLogin.setVisibility(View.GONE); // Hide progress bar
                }
            }
        });
    }
}



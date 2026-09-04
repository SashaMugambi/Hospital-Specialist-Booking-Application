package com.example.metrocareapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class signup extends AppCompatActivity {
    private EditText etName, etEmail, etPassword;
    private RadioGroup radioGroupGender;
    private Spinner spinnerCategory;
    private Button btnenter, btnCancel;
    private FirebaseAuth mAuth; // FirebaseAuth instance
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI items
        etName = findViewById(R.id.Username);
        etEmail = findViewById(R.id.email);
        etPassword = findViewById(R.id.password);
        radioGroupGender = findViewById(R.id.genderRadioGroup);
        spinnerCategory = findViewById(R.id.dropdown);
        btnenter = findViewById(R.id.signup_button);
        btnCancel = findViewById(R.id.cancel_button);

        // Initialize FirebaseAuth instance
        mAuth = FirebaseAuth.getInstance();

        // Initialize Firebase database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        // Create an adapter for the dropdown (categories)
        String[] category = {"Select Category", "Staff", "Student"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, category);
        spinnerCategory.setAdapter(adapter);

        // Button onClickListener for Signup
        btnenter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signUpUser(); // Method to handle the user signup
            }
        });

        // Button onClickListener for Cancel
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate back to LoginPage
                Intent intent = new Intent(signup.this, loginpage.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void signUpUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        RadioButton selectedGenderButton = findViewById(selectedGenderId);
        String gender = (selectedGenderButton != null) ? selectedGenderButton.getText().toString() : "";
        String category = spinnerCategory.getSelectedItem().toString();

        // Validation
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(password) ||
                TextUtils.isEmpty(gender) || category.equals("Select Category")) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create user in Firebase Authentication
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // On successful sign up, get the user UID
                            String userId = mAuth.getCurrentUser().getUid();

                            // Create a hashmap to store additional user data (name, gender, category)
                            HashMap<String, Object> userMap = new HashMap<>();
                            userMap.put("name", name);
                            userMap.put("email", email);
                            userMap.put("gender", gender);
                            userMap.put("category", category);

                            // Save user data to Firebase Realtime Database
                            databaseReference.child(userId).setValue(userMap)
                                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()) {
                                                // Data saved successfully
                                                Toast.makeText(signup.this, "User created and data saved", Toast.LENGTH_SHORT).show();

                                                // Navigate to the login page
                                                Intent intent = new Intent(signup.this, loginpage.class);
                                                startActivity(intent);
                                                finish();
                                            } else {
                                                // Error saving data to Realtime Database
                                                Toast.makeText(signup.this, "Failed to save data", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                        } else {
                            // Error creating user in Firebase Authentication
                            Toast.makeText(signup.this, "Sign Up Failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}




















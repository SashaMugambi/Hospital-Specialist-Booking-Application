package com.example.metrocareapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class dental extends AppCompatActivity {

    private EditText username, number2, phonenumber2;
    private DatabaseReference databaseReference;
    private Button btnenter, btnCancel;
    private ListView listViewUsers;

    // Declare the adapter and lists
    private ArrayAdapter<String> adapter;
    private List<String> userDetails = new ArrayList<>();
    private List<String> userIds = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dental);

        // Initialize views
        username = findViewById(R.id.Username);
        number2 = findViewById(R.id.number2);
        phonenumber2 = findViewById(R.id.PhoneNumber2);
        btnenter = findViewById(R.id.enter);
        btnCancel = findViewById(R.id.cancel);

        // Initialize Firebase database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        // Initialize ListView
        listViewUsers = findViewById(R.id.list_view);  // Assuming you have this ListView in your layout

        // Set up the adapter for the ListView
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, userDetails);
        listViewUsers.setAdapter(adapter);  // Connect the ListView with the adapter

        // Load users from Firebase
        loadUsersFromFirebase();

        // Set the Cancel button click listener to navigate to Dashboard
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), dashboard.class);
                startActivity(intent);
                finish();
            }
        });

        // Set the Enter button click listener to save data to Firebase
        btnenter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataToFirebase();
            }
        });

        listViewUsers.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Get the clicked item
                getUserData(position);
            }
        });
    }

    private void getUserData(int position) {
        String selectedUserId = userIds.get(position);

        // Create the dialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Details");

        // Inflate the custom layout
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_user, null);
        builder.setView(view);

        EditText edtName = view.findViewById(R.id.edtName);
        EditText edtID = view.findViewById(R.id.edtID);
        EditText edtPhone = view.findViewById(R.id.edtPhone);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String newName = edtName.getText().toString();
            String newID = edtID.getText().toString();
            String newPhone = edtPhone.getText().toString();

            // Overwrite data in Firebase
            databaseReference.child(selectedUserId).child("name").setValue(newName);
            databaseReference.child(selectedUserId).child("id").setValue(newID);
            databaseReference.child(selectedUserId).child("phone").setValue(newPhone);

            Toast.makeText(this, "User updated", Toast.LENGTH_SHORT).show();
        });


        // Delete button to remove the user from Firebase
        builder.setNegativeButton("Delete", (dialog, which) -> {
            databaseReference.child(selectedUserId).removeValue();
        });

        // Cancel button to dismiss the dialog
        builder.setNeutralButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.show();
    }


    // Method to load users from Firebase and display them in the ListView
    private void loadUsersFromFirebase() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                userDetails.clear();  // Clear the existing list of users
                userIds.clear();  // Clear the list of user IDs

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    String name = dataSnapshot.child("name").getValue(String.class);
                    String id = dataSnapshot.child("id").getValue(String.class);  // Assuming the ID is stored as "id"
                    String phone = dataSnapshot.child("phone").getValue(String.class);  // Assuming phone is stored as "phone"

                    // Combine name, id, and phone into a single string
                    String userInfo = "Name: " + name + "\nID: " + id + "\nPhone: " + phone;

                    // Add user info and user ID to respective lists
                    userIds.add(dataSnapshot.getKey());
                    userDetails.add(userInfo);
                }

                // Notify the adapter that data has changed
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(getApplicationContext(), "Failed to load users", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Method to save data to Firebase Realtime Database
    private void sendDataToFirebase() {
        String name = username.getText().toString().trim();
        String id = number2.getText().toString().trim();
        String phone = phonenumber2.getText().toString().trim();

        if (name.isEmpty() || id.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create a hashmap to store data
        HashMap<String, Object> userMap = new HashMap<>();
        userMap.put("name", name);
        userMap.put("id", id);
        userMap.put("phone", phone);

        // Send data to Firebase Realtime Database
        databaseReference.push().setValue(userMap).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(getApplicationContext(), "Data saved successfully", Toast.LENGTH_SHORT).show();
                username.setText("");
                number2.setText("");
                phonenumber2.setText("");
            } else {
                Toast.makeText(getApplicationContext(), "Failed to save data", Toast.LENGTH_SHORT).show();
            }
        });
    }


}




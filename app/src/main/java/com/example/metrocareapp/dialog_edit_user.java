package com.example.metrocareapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class dialog_edit_user extends AppCompatActivity {

    private DatabaseReference databaseReference;
    private List<String> userIds = new ArrayList<>();
    private List<String> userDetails = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_edit_user); // Make sure this layout exists

        // Initialize Firebase reference
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // Call function to retrieve users from Firebase
        retrieveUsersFromFirebase();
    }

    // Function to retrieve users from Firebase and populate the lists
    private void retrieveUsersFromFirebase() {
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // Clear the lists before adding fresh data
                userIds.clear();
                userDetails.clear();

                for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                    String userId = userSnapshot.getKey();
                    String name = userSnapshot.child("name").getValue(String.class);
                    String id = userSnapshot.child("id").getValue(String.class);
                    String phone = userSnapshot.child("phone").getValue(String.class);

                    userIds.add(userId);
                    userDetails.add(name + " - " + id + " - " + phone);
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                // Handle error
            }
        });
    }

    // Function to show the edit/delete dialog
    private void showEditDeleteDialog(int position) {
        String selectedUserId = userIds.get(position);
        String[] userData = userDetails.get(position).split(" - ");
        String selectedUserName = userData[0];
        String selectedUserID = userData[1];
        String selectedUserPhone = userData[2];

        // Create the AlertDialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(getApplicationContext()); // Correct context

        builder.setTitle("Edit or Delete User");

        // Inflate the custom layout for dialog
        LayoutInflater inflater = LayoutInflater.from(getApplicationContext()); // Correct inflater usage
        View view = inflater.inflate(R.layout.dialog_edit_user, null);  // Ensure this layout exists
        EditText edtName = view.findViewById(R.id.edtName);
        EditText edtID = view.findViewById(R.id.edtID);
        EditText edtPhone = view.findViewById(R.id.edtPhone);

        // Pre-fill the EditText fields with current values
        edtName.setText(selectedUserName);
        edtID.setText(selectedUserID);
        edtPhone.setText(selectedUserPhone);

        // Set the view for the dialog
        builder.setView(view);

        // Set the positive button to update user data
        builder.setPositiveButton("Update", (dialog, which) -> {
            String newName = edtName.getText().toString();
            String newID = edtID.getText().toString();
            String newPhone = edtPhone.getText().toString();

            // Update Firebase with the new values
            databaseReference.child(selectedUserId).child("name").setValue(newName);
            databaseReference.child(selectedUserId).child("id").setValue(newID);
            databaseReference.child(selectedUserId).child("phone").setValue(newPhone);
        });

        // Set the negative button to delete user from Firebase
        builder.setNegativeButton("Delete", (dialog, which) -> {
            databaseReference.child(selectedUserId).removeValue();
        });

        // Set the neutral button to cancel the action
        builder.setNeutralButton("Cancel", (dialog, which) -> dialog.dismiss());

        // Show the dialog
        builder.show();
    }
}

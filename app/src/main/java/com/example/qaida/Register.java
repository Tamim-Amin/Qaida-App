package com.example.qaida;


import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import android.util.Patterns;

public class Register extends AppCompatActivity {

    EditText editEmail, editPassword, editFullName, editUsername;
    Button signUpButton;
    TextView loginLink;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editEmail = findViewById(R.id.editTextEmail);
        editPassword = findViewById(R.id.editTextPassword);
        editFullName = findViewById(R.id.editTextFullName);
        editUsername = findViewById(R.id.editTextUsername);
        signUpButton = findViewById(R.id.signUpButton);
        loginLink = findViewById(R.id.textLogin);

        mAuth = FirebaseAuth.getInstance();

        signUpButton.setOnClickListener(v -> {
            String email = editEmail.getText().toString().trim();
            String password = editPassword.getText().toString().trim();
            String fullName = editFullName.getText().toString().trim();
            String username = editUsername.getText().toString().trim();

            if (fullName.isEmpty()) {
                editFullName.setError("Full name is required");
                editFullName.requestFocus();
            } else if (username.isEmpty()) {
                editUsername.setError("Username is required");
                editUsername.requestFocus();
            } else if (email.isEmpty()) {
                editEmail.setError("Email is required");
                editEmail.requestFocus();
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                editEmail.setError("Enter a valid email");
                editEmail.requestFocus();
            } else if (password.isEmpty()) {
                editPassword.setError("Password is required");
                editPassword.requestFocus();
            } else if (password.length() < 6) {
                editPassword.setError("Password must be at least 6 characters");
                editPassword.requestFocus();
            } else {
                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Toast.makeText(Register.this, "Registration successful", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(Register.this, Login.class);
                                startActivity(intent);
                                finish();
                            } else {
                                Toast.makeText(Register.this, "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });


        loginLink.setOnClickListener(v -> {
            Intent intent = new Intent(Register.this, Login.class);
            startActivity(intent);
        });
    }
}
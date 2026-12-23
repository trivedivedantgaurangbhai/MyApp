package com.example.loginapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class SignUpActivity extends AppCompatActivity {

    EditText usernameEt, emailEt, contactEt, passwordEt, confirmPasswordEt;
    Button signUpBtn;
    TextView loginTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        usernameEt = findViewById(R.id.username);
        emailEt = findViewById(R.id.email);
        contactEt = findViewById(R.id.contact);
        passwordEt = findViewById(R.id.password);
        confirmPasswordEt = findViewById(R.id.confirmPassword);
        signUpBtn = findViewById(R.id.signUpBtn);
        loginTv = findViewById(R.id.loginTv);

        signUpBtn.setOnClickListener(this::validateAndSignUp);

        loginTv.setOnClickListener(v -> {
            Intent intent = new Intent(SignUpActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }

    private void validateAndSignUp(View view) {
        String username = usernameEt.getText().toString().trim();
        String email = emailEt.getText().toString().trim();
        String contact = contactEt.getText().toString().trim();
        String password = passwordEt.getText().toString().trim();
        String confirmPassword = confirmPasswordEt.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            usernameEt.setError("Username is required");
            usernameEt.requestFocus();
            return;
        }

        if (username.length() < 3) {
            usernameEt.setError("Username must be at least 3 characters");
            usernameEt.requestFocus();
            return;
        }

        if (username.contains(" ")) {
            usernameEt.setError("Username cannot contain spaces");
            usernameEt.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            emailEt.setError("Email is required");
            emailEt.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEt.setError("Enter a valid email address");
            emailEt.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(contact)) {
            contactEt.setError("Contact number is required");
            contactEt.requestFocus();
            return;
        }

        if (contact.length() != 10) {
            contactEt.setError("Enter a valid 10-digit contact number");
            contactEt.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEt.setError("Password is required");
            passwordEt.requestFocus();
            return;
        }

        if (password.length() < 6) {
            passwordEt.setError("Password must be at least 6 characters");
            passwordEt.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            confirmPasswordEt.setError("Confirm password is required");
            confirmPasswordEt.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordEt.setError("Passwords do not match");
            confirmPasswordEt.requestFocus();
            return;
        } else {
            Snackbar.make(view, "Sign Up Successful", Snackbar.LENGTH_SHORT)
                    .setAction("OK", actionView ->
                            Toast.makeText(SignUpActivity.this, "Sign Up Successful", Toast.LENGTH_SHORT).show()
                    )
                    .show();

            Intent intent = new Intent(SignUpActivity.this, DashboardActivity.class);
            startActivity(intent);
        }
    }
}
package com.example.loginapp;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    public EditText emailEt, newPasswordEt, confirmNewPasswordEt;
    public Button resetPasswordBtn;
    public TextView backToLoginTv;
    public SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        db = openOrCreateDatabase("LoginApp", MODE_PRIVATE, null);

        String createTableQuery = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "email TEXT, " +
                "contact TEXT, " +
                "password TEXT)";
        db.execSQL(createTableQuery);

        emailEt = findViewById(R.id.email);
        newPasswordEt = findViewById(R.id.newPassword);
        confirmNewPasswordEt = findViewById(R.id.confirmNewPassword);
        resetPasswordBtn = findViewById(R.id.resetPasswordBtn);
        backToLoginTv = findViewById(R.id.backToLoginTv);

        resetPasswordBtn.setOnClickListener(this::validateAndResetPassword);

        backToLoginTv.setOnClickListener(v -> {
            Intent intent = new Intent(ForgotPasswordActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }

    private void validateAndResetPassword(View view) {
        String email = emailEt.getText().toString().trim();
        String newPassword = newPasswordEt.getText().toString().trim();
        String confirmNewPassword = confirmNewPasswordEt.getText().toString().trim();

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

        if (TextUtils.isEmpty(newPassword)) {
            newPasswordEt.setError("New password is required");
            newPasswordEt.requestFocus();
            return;
        }

        if (newPassword.length() < 6) {
            newPasswordEt.setError("Password must be at least 6 characters");
            newPasswordEt.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(confirmNewPassword)) {
            confirmNewPasswordEt.setError("Confirm new password is required");
            confirmNewPasswordEt.requestFocus();
            return;
        }

        if (!newPassword.equals(confirmNewPassword)) {
            confirmNewPasswordEt.setError("Passwords do not match");
            confirmNewPasswordEt.requestFocus();
            return;
        } else {
            Cursor cursor = db.rawQuery(
                    "SELECT * FROM users WHERE email = ?",
                    new String[]{email}
            );

            if (cursor.getCount() > 0) {
                cursor.close();
                String updateQuery = "UPDATE users SET password = ? WHERE email = ?";
                db.execSQL(updateQuery, new Object[]{newPassword, email});

                Toast.makeText(ForgotPasswordActivity.this, "Password Reset Successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(ForgotPasswordActivity.this, MainActivity.class);
                startActivity(intent);
            } else {
                cursor.close();
                Toast.makeText(ForgotPasswordActivity.this, "Invalid Email: User not found", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
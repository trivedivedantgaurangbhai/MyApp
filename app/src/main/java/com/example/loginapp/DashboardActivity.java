package com.example.loginapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class DashboardActivity extends AppCompatActivity {

    public Button productBtn, updatePasswordBtn, logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        productBtn = findViewById(R.id.productBtn);
        updatePasswordBtn = findViewById(R.id.updatePasswordBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        productBtn.setOnClickListener(v -> {
            Snackbar.make(v, "Product Clicked", Snackbar.LENGTH_SHORT)
                    .setAction("OK", actionView ->
                            Toast.makeText(DashboardActivity.this, "Product Clicked", Toast.LENGTH_SHORT).show()
                    )
                    .show();
        });

        updatePasswordBtn.setOnClickListener(v -> {
            Snackbar.make(v, "Update Password Clicked", Snackbar.LENGTH_SHORT)
                    .setAction("OK", actionView ->
                            Toast.makeText(DashboardActivity.this, "Update Password Clicked", Toast.LENGTH_SHORT).show()
                    )
                    .show();

            Intent intent = new Intent(DashboardActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        logoutBtn.setOnClickListener(v -> {
            Snackbar.make(v, "Logged Out", Snackbar.LENGTH_SHORT)
                    .setAction("OK", actionView ->
                            Toast.makeText(DashboardActivity.this, "Logged Out", Toast.LENGTH_SHORT).show()
                    )
                    .show();

            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }
}
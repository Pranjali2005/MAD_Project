package com.example.final_project.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.final_project.R;
import com.example.final_project.database.DBHelper;

public class LoginActivity extends AppCompatActivity {

    EditText email, pass;
    Button loginBtn;
    TextView signup;
    DBHelper db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);

        db = new DBHelper(this);

        email = findViewById(R.id.email);
        pass = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);
        signup = findViewById(R.id.signup);

        // ✅ LOGIN BUTTON
        loginBtn.setOnClickListener(v -> {

            String e = email.getText().toString().trim();
            String p = pass.getText().toString().trim();

            if (e.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean ok = db.login(e, p);

            if (ok) {
                SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);
                sp.edit().putString("email", e).apply();

                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            }
        });

        // ✅ THIS IS WHAT YOU WERE MISSING
        signup.setOnClickListener(v -> {
            Intent i = new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(i);
        });
    }
}
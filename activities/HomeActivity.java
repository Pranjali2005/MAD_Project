package com.example.final_project.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.final_project.R;

public class HomeActivity extends AppCompatActivity {

    String email;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_home);

        // ✅ SAFE EMAIL LOAD
        SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);
        email = sp.getString("email", "");

//        if (email.isEmpty()) {
//            Toast.makeText(this, "Login again", Toast.LENGTH_SHORT).show();
//            finish();
//            return;
//        }

        findViewById(R.id.addComplaint).setOnClickListener(v ->
                startActivity(new android.content.Intent(this, AddComplaintActivity.class)));

        findViewById(R.id.viewComplaint).setOnClickListener(v ->
                startActivity(new android.content.Intent(this, ViewComplaintActivity.class)));
    }
}
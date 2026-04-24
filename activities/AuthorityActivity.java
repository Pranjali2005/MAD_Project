package com.example.final_project.activities;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.final_project.R;
import com.example.final_project.adapter.ComplaintAdapter;
import com.example.final_project.database.DBHelper;
import com.example.final_project.model.ComplaintModel;

import java.util.ArrayList;

public class AuthorityActivity extends AppCompatActivity {

    RecyclerView rv;
    DBHelper db;
    ArrayList<ComplaintModel> list;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_admin);

        rv = findViewById(R.id.recycler);
        db = new DBHelper(this);

        rv.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        list = new ArrayList<>();

        Cursor c = db.getAllComplaints();

        if (c != null) {
            while (c.moveToNext()) {
                list.add(new ComplaintModel(
                        c.getInt(0),
                        c.getString(1),
                        c.getString(2),
                        c.getString(3),
                        c.getString(4),
                        c.getString(5),
                        c.getString(6)
                ));
            }
            c.close();
        }

        // ✅ FIXED ORDER (VERY IMPORTANT)
        rv.setAdapter(new ComplaintAdapter(this, list, false, true, db));
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);

        if (res == RESULT_OK && data != null) {

            Uri uri = data.getData();

            if (uri != null) {
                db.updateProof(req, uri.toString());
                loadData();
            }
        }
    }
}
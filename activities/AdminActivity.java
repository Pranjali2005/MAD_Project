package com.example.final_project.activities;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import com.example.final_project.R;
import com.example.final_project.adapter.ComplaintAdapter;
import com.example.final_project.database.DBHelper;
import com.example.final_project.model.ComplaintModel;

import java.util.*;

public class AdminActivity extends AppCompatActivity {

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

        // ✅ FIXED LINE
        rv.setAdapter(new ComplaintAdapter(this, list, true, false, db));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {

            Uri uri = null;

            if (data.getData() != null) {
                uri = data.getData();
            } else if (data.getExtras() != null) {
                android.graphics.Bitmap photo =
                        (android.graphics.Bitmap) data.getExtras().get("data");

                uri = Uri.parse(android.provider.MediaStore.Images.Media.insertImage(
                        getContentResolver(),
                        photo,
                        "Proof",
                        null
                ));
            }

            if (uri != null) {
                db.updateProof(requestCode, uri.toString());
                loadData();
            }
        }
    }

}
package com.example.final_project.database;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context c) {
        super(c, "ComplaintDB", null, 5);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // USERS WITH ROLE
        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT,email TEXT,password TEXT,role TEXT)");

        // COMPLAINTS
        db.execSQL("CREATE TABLE complaints(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT," +
                "description TEXT," +
                "image TEXT," +
                "status TEXT," +
                "date TEXT," +
                "proof_image TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,int a,int b){
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS complaints");
        onCreate(db);
    }

    // REGISTER (default USER)
    public boolean register(String e, String p){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("email", e);
        cv.put("password", p);
        cv.put("role", "user"); // default role
        return db.insert("users", null, cv) != -1;
    }

    // LOGIN
    public boolean login(String e,String p){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?", new String[]{e,p});
        boolean exists = c.getCount() > 0;
        c.close();
        return exists;
    }

    // GET ROLE
    public String getRole(String e,String p){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT role FROM users WHERE email=? AND password=?", new String[]{e,p});

        if (c.moveToFirst()) {
            String role = c.getString(0);
            c.close();
            return role;
        }

        c.close();
        return "user";
    }

    // ADD COMPLAINT
    public void addComplaint(String e,String d,String img,String date){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("email",e);
        cv.put("description",d);
        cv.put("image",img);
        cv.put("status","Pending");
        cv.put("date",date);
        cv.put("proof_image","");

        db.insert("complaints",null,cv);
    }

    public Cursor getUserComplaints(String e){
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM complaints WHERE email=? ORDER BY id DESC", new String[]{e});
    }

    public Cursor getAllComplaints() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM complaints ORDER BY id DESC", null);
    }

    // AUTHORITY → upload proof
    public void updateProof(int id, String proofPath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("proof_image", proofPath);
        db.update("complaints", cv, "id=?", new String[]{String.valueOf(id)});
    }

    // ADMIN → resolve/reject
    public void updateStatus(int id, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", status);
        db.update("complaints", cv, "id=?", new String[]{String.valueOf(id)});
    }
}
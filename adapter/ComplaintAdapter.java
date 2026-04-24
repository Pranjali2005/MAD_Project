package com.example.final_project.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.*;
import android.widget.*;

import androidx.recyclerview.widget.RecyclerView;

import com.example.final_project.R;
import com.example.final_project.database.DBHelper;
import com.example.final_project.model.ComplaintModel;

import java.util.List;

public class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.VH> {

    Context context;
    List<ComplaintModel> list;
    boolean isAdmin;
    boolean isAuthority;
    DBHelper db;

    public ComplaintAdapter(Context c, List<ComplaintModel> l, boolean isAdmin, boolean isAuthority, DBHelper db) {
        this.context = c;
        this.list = l;
        this.isAdmin = isAdmin;
        this.isAuthority = isAuthority;
        this.db = db;
    }

    class VH extends RecyclerView.ViewHolder {
        TextView desc, status, date;
        ImageView image, proof;
        Button resolve, reject;

        VH(View v) {
            super(v);
            desc = v.findViewById(R.id.desc);
            status = v.findViewById(R.id.status);
            date = v.findViewById(R.id.date);
            image = v.findViewById(R.id.image);
            proof = v.findViewById(R.id.proofImage);
            resolve = v.findViewById(R.id.resolve);
            reject = v.findViewById(R.id.reject);
        }
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p, int v) {
        return new VH(LayoutInflater.from(context).inflate(R.layout.item_complaint, p, false));
    }

    @Override
    public void onBindViewHolder(VH h, int i) {

        ComplaintModel m = list.get(i);

        h.desc.setText(m.getDescription());
        h.status.setText("Status: " + m.getStatus());
        h.date.setText(m.getDate());

        // STATUS COLOR
        if (m.getStatus().equals("Resolved"))
            h.status.setTextColor(Color.GREEN);
        else if (m.getStatus().equals("Rejected"))
            h.status.setTextColor(Color.RED);
        else
            h.status.setTextColor(Color.parseColor("#FFA500"));

        // USER IMAGE
        if (m.getImage() != null && !m.getImage().isEmpty()) {
            h.image.setImageURI(Uri.parse(m.getImage()));
        }

        // PROOF IMAGE
        if (m.getProofImage() != null && !m.getProofImage().isEmpty()) {
            h.proof.setVisibility(View.VISIBLE);
            h.proof.setImageURI(Uri.parse(m.getProofImage()));
        } else {
            h.proof.setVisibility(View.GONE);
        }

        // ================= AUTHORITY =================
        if (isAuthority) {

            h.resolve.setVisibility(View.VISIBLE);
            h.reject.setVisibility(View.GONE);

            h.resolve.setText("Upload Proof");

            h.resolve.setOnClickListener(v -> {
                Intent g = new Intent(Intent.ACTION_PICK);
                g.setType("image/*");
                ((Activity) context).startActivityForResult(g, m.getId());
            });
        }

        // ================= ADMIN =================
        else if (isAdmin) {

            h.resolve.setVisibility(View.VISIBLE);
            h.reject.setVisibility(View.VISIBLE);

            h.resolve.setText("Resolve");

            h.resolve.setOnClickListener(v -> {
                db.updateStatus(m.getId(), "Resolved");
                m.setStatus("Resolved");
                notifyItemChanged(i);
            });

            h.reject.setOnClickListener(v -> {
                db.updateStatus(m.getId(), "Rejected");
                m.setStatus("Rejected");
                notifyItemChanged(i);
            });
        }

        // ================= USER =================
        else {
            h.resolve.setVisibility(View.GONE);
            h.reject.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
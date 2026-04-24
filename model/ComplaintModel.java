package com.example.final_project.model;

public class ComplaintModel {

    int id;
    String user, description, image, status, date, proofImage;

    public ComplaintModel(int id, String user, String description,
                          String image, String status, String date, String proofImage) {
        this.id = id;
        this.user = user;
        this.description = description;
        this.image = image;
        this.status = status;
        this.date = date;
        this.proofImage = proofImage;
    }

    public int getId() { return id; }
    public String getUser() { return user; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public String getStatus() { return status; }
    public String getDate() { return date; }
    public String getProofImage() { return proofImage; }

    public void setStatus(String status) {
        this.status = status;
    }
}
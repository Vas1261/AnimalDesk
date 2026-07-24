package com.example.resume;

import android.widget.ImageView;
import android.widget.TextView;

public class model {
     private String ID;
    TextView Dose;
    TextView Date;
    ImageView image;

    public model(String ID, TextView dose, TextView date, ImageView image) {
        this.ID = ID;
        Dose = dose;
        Date = date;
        this.image = image;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public TextView getDose() {
        return Dose;
    }

    public void setDose(TextView dose) {
        Dose = dose;
    }

    public TextView getDate() {
        return Date;
    }

    public void setDate(TextView date) {
        Date = date;
    }

    public ImageView getImage() {
        return image;
    }

    public void setImage(ImageView image) {
        this.image = image;
    }
}

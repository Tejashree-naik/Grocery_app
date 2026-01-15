package com.example.groceryapp.models;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Payment {
    private String user;
    private double total;
    private String timestamp;

    public Payment(String user, double total) {
        this.user = user;
        this.total = total;
        this.timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
    }

    public Payment(String user, double total, String timestamp) {
        this.user = user;
        this.total = total;
        this.timestamp = timestamp;
    }

    public String getUser() {
        return user;
    }

    public double getTotal() {
        return total;
    }

    public String getTimestamp() {
        return timestamp;
    }
}



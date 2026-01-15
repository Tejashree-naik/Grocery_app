package com.example.groceryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class CustomerDashboardActivity extends AppCompatActivity {
    Button btnCategories, btnCart, btnLogout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_dashboard);

        btnCategories = findViewById(R.id.btnCategories);
        btnCart = findViewById(R.id.btnCart);
        btnLogout = findViewById(R.id.btnLogoutCust);

        btnCategories.setOnClickListener(v -> startActivity(new Intent(this, CategoryActivity.class)));
        btnCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        btnLogout.setOnClickListener(v -> finish());
    }
}

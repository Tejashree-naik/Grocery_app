package com.example.groceryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {
    Button btnAddItem, btnManageItems, btnViewPayments, btnLogout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        btnAddItem = findViewById(R.id.btnAddItem);
        btnManageItems = findViewById(R.id.btnManageItems);
        btnViewPayments = findViewById(R.id.btnViewPayments);
        btnLogout = findViewById(R.id.btnLogout);

        btnAddItem.setOnClickListener(v -> startActivity(new Intent(this, AddEditItemActivity.class)));
        btnManageItems.setOnClickListener(v -> startActivity(new Intent(this, ManageItemsActivity.class)));
        btnViewPayments.setOnClickListener(v -> startActivity(new Intent(this, AdminPaymentsActivity.class)));
        btnLogout.setOnClickListener(v -> { finish(); });

    }
}

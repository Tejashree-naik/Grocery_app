package com.example.groceryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.groceryapp.models.Payment;

public class PaymentActivity extends AppCompatActivity {
    TextView tvTotal;
    Button btnPayNow;
    DBHelper db;
    String username = "user"; // in real app pass username; here we default to 'user'

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);
        tvTotal = findViewById(R.id.tvPaymentTotal);
        btnPayNow = findViewById(R.id.btnPayNow);
        db = new DBHelper(this);

        double total = getIntent().getDoubleExtra("total", 0.0);
        tvTotal.setText("Amount to pay: ₹" + total);

        btnPayNow.setOnClickListener(v -> {
            // Dummy payment: create payment record, decrement items, clear cart
            Payment p = new Payment(username, total);
            db.createPayment(p);
            // decrement stock
            db.decrementItemQuantityAfterPurchase();
            // clear cart
            db.clearCart();
            Toast.makeText(this, "Payment successful", Toast.LENGTH_LONG).show();
            // go back to customer dashboard
            Intent i = new Intent(this, CustomerDashboardActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}

package com.example.groceryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp.models.CartItem;

import java.util.List;

public class CartActivity extends AppCompatActivity {
    RecyclerView rv;
    TextView tvTotal;
    Button btnPay;
    DBHelper db;
    CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rv = findViewById(R.id.rvCart);
        tvTotal = findViewById(R.id.tvCartTotal);
        btnPay = findViewById(R.id.btnPay);
        db = new DBHelper(this);

        rv.setLayoutManager(new LinearLayoutManager(this));
        loadCart();

        btnPay.setOnClickListener(v -> {
            // compute total
            List<CartItem> cart = db.getCartItems();
            double total = 0;
            for (CartItem ci : cart) total += ci.getPrice() * ci.getQuantity();  // fixed here
            if (cart.size() == 0) {
                Toast.makeText(this, "Cart empty", Toast.LENGTH_SHORT).show();
                return;
            }
            // go to PaymentActivity passing total
            Intent i = new Intent(this, PaymentActivity.class);
            i.putExtra("total", total);
            startActivity(i);
        });
    }

    private void loadCart() {
        List<CartItem> cart = db.getCartItems();
        adapter = new CartAdapter(this, cart, id -> {
            db.removeCartItem(id);
            loadCart();
        });
        rv.setAdapter(adapter);

        double total = 0;
        for (CartItem c : cart) total += c.getPrice() * c.getQuantity();  // fixed here
        tvTotal.setText("Total: ₹" + total);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCart();
    }
}

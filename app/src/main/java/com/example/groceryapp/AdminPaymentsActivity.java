package com.example.groceryapp;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.groceryapp.models.Payment;
import com.example.groceryapp.adapters.PaymentAdapter;

import java.util.List;

public class AdminPaymentsActivity extends AppCompatActivity {
    ListView lv;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_payments);

        lv = findViewById(R.id.lvPayments);
        db = new DBHelper(this);

        List<Payment> payments = db.getAllPayments();

        PaymentAdapter adapter = new PaymentAdapter(this, payments);
        lv.setAdapter(adapter);
    }
}

package com.example.groceryapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ArrayAdapter;
import com.example.groceryapp.R;
import com.example.groceryapp.models.Payment;

import java.util.List;

public class PaymentAdapter extends ArrayAdapter<Payment> {
    public PaymentAdapter(Context context, List<Payment> payments) {
        super(context, 0, payments);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Payment payment = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_payment, parent, false);
        }

        TextView tvUser = convertView.findViewById(R.id.tvUser);
        TextView tvAmount = convertView.findViewById(R.id.tvAmount);
        TextView tvDateTime = convertView.findViewById(R.id.tvDateTime);

        tvUser.setText(payment.getUser());   // Corrected here
        tvAmount.setText("₹" + payment.getTotal());
        tvDateTime.setText(payment.getTimestamp());

        return convertView;
    }
}

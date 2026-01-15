// CategoryItemAdapter.java
package com.example.groceryapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp.models.Item;

import java.util.List;

public class CategoryItemAdapter extends RecyclerView.Adapter<CategoryItemAdapter.ViewHolder> {

    private final Context context;
    private final List<Item> itemList;
    private final ItemActionListener listener;

    public interface ItemActionListener {
        void onAddToCart(Item item, int qty);
    }

    public CategoryItemAdapter(Context context, List<Item> itemList, ItemActionListener listener) {
        this.context = context;
        this.itemList = itemList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_category, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Item item = itemList.get(position);
        holder.tvName.setText(item.getName());
        holder.tvCategory.setText("Category: " + item.getCategory());
        holder.tvPrice.setText("Price: $" + item.getPrice());
        holder.tvQuantity.setText("Available: " + item.getQuantity());
        holder.tvSelectedQuantity.setText("1"); // default quantity

        // Increase quantity
        holder.btnIncrease.setOnClickListener(v -> {
            int currentQty = Integer.parseInt(holder.tvSelectedQuantity.getText().toString());
            if (currentQty < item.getQuantity()) {
                currentQty++;
                holder.tvSelectedQuantity.setText(String.valueOf(currentQty));
            } else {
                Toast.makeText(context, "Out of stock", Toast.LENGTH_SHORT).show();
            }
        });

        // Decrease quantity
        holder.btnDecrease.setOnClickListener(v -> {
            int currentQty = Integer.parseInt(holder.tvSelectedQuantity.getText().toString());
            if (currentQty > 1) {
                currentQty--;
                holder.tvSelectedQuantity.setText(String.valueOf(currentQty));
            }
        });

        // Add to cart
        holder.btnAdd.setOnClickListener(v -> {
            int qty = Integer.parseInt(holder.tvSelectedQuantity.getText().toString());
            listener.onAddToCart(item, qty);
        });

        // You can load image using Glide or Picasso here if needed
        // Glide.with(context).load(item.getImageUri()).into(holder.ivImage);
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    // ViewHolder class
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvPrice, tvQuantity, tvSelectedQuantity;
        Button btnAdd, btnIncrease, btnDecrease;
        ImageView ivImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvItemName);
            tvCategory = itemView.findViewById(R.id.tvItemCategory);
            tvPrice = itemView.findViewById(R.id.tvItemPrice);
            tvQuantity = itemView.findViewById(R.id.tvItemQuantity);
            tvSelectedQuantity = itemView.findViewById(R.id.tvSelectedQuantity);
            btnAdd = itemView.findViewById(R.id.btnAddToCart);
            btnIncrease = itemView.findViewById(R.id.btnIncrease);
            btnDecrease = itemView.findViewById(R.id.btnDecrease);
            ivImage = itemView.findViewById(R.id.ivItemImage);
        }
    }
}

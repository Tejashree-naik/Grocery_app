package com.example.groceryapp;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp.models.CartItem;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {
    Context ctx;
    List<CartItem> list;
    OnRemoveListener listener;
    public interface OnRemoveListener{ void onRemove(int cartId); }

    public CartAdapter(Context ctx, List<CartItem> list, OnRemoveListener listener){
        this.ctx = ctx; this.list = list; this.listener = listener;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.row_cart_item, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        CartItem c = list.get(position);
        holder.tvName.setText(c.getName());
        holder.tvQty.setText("Qty: " + c.getQuantity());
        holder.tvPrice.setText("₹"+c.getPrice());
        // load image
        String img = c.getImageUri();
        if(img != null && !img.isEmpty()){
            int resId = ctx.getResources().getIdentifier(img, "drawable", ctx.getPackageName());
            if(resId!=0) holder.iv.setImageResource(resId); else holder.iv.setImageURI(Uri.parse(img));
        } else holder.iv.setImageResource(android.R.drawable.ic_menu_report_image);

        holder.btnRemove.setOnClickListener(v -> listener.onRemove(c.getCartId()));

    }

    @Override public int getItemCount(){ return list.size(); }

    class VH extends RecyclerView.ViewHolder{
        ImageView iv;
        TextView tvName, tvQty, tvPrice;
        Button btnRemove;
        public VH(@NonNull View itemView) {
            super(itemView);
            iv = itemView.findViewById(R.id.ivCartItem);
            tvName = itemView.findViewById(R.id.tvCartName);
            tvQty = itemView.findViewById(R.id.tvCartQty);
            tvPrice = itemView.findViewById(R.id.tvCartPrice);
            btnRemove = itemView.findViewById(R.id.btnRemoveCart);
        }
    }
}

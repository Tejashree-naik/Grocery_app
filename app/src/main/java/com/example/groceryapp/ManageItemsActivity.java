package com.example.groceryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp.models.Item;

import java.util.List;

public class ManageItemsActivity extends AppCompatActivity implements ItemAdapter.ItemActionListener {

    RecyclerView rv;
    DBHelper db;
    ItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_items);

        rv = findViewById(R.id.rvItems);
        db = new DBHelper(this);

        rv.setLayoutManager(new LinearLayoutManager(this));

        loadItems();
    }

    private void loadItems() {
        List<Item> list = db.getAllItems();
        adapter = new ItemAdapter(this, list, this);
        rv.setAdapter(adapter);
    }

    @Override
    public void onAddToCart(Item item) {

    }

    @Override
    public void onEdit(Item item) {
        Intent i = new Intent(this, AddEditItemActivity.class);
        i.putExtra("itemId", item.getId());
        startActivity(i);
    }

    @Override
    public void onDelete(Item item) {
        new AlertDialog.Builder(this)
                .setTitle("Delete")
                .setMessage("Delete " + item.getName() + " ?")
                .setPositiveButton("Yes", (d, w) -> {
                    db.deleteItem(item.getId());
                    adapter.removeItem(item);
                    Toast.makeText(this, item.getName() + " deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", null).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadItems();
    }
}

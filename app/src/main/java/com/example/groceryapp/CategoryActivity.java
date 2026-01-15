package com.example.groceryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.groceryapp.models.CartItem;
import com.example.groceryapp.models.Item;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CategoryActivity extends AppCompatActivity implements CategoryItemAdapter.ItemActionListener {

    private Spinner spCategories;
    private RecyclerView rvItems;
    private DBHelper db;
    private CategoryItemAdapter adapter;
    private List<Item> currentList = new ArrayList<>();

    // For background operations
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        spCategories = findViewById(R.id.spCategories);
        rvItems = findViewById(R.id.rvCategoryItems);
        db = new DBHelper(this);
        rvItems.setLayoutManager(new LinearLayoutManager(this));

        loadCategoriesAndItems();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCategoriesAndItems();
    }

    private void loadCategoriesAndItems() {
        executor.execute(() -> {
            // Fetch all items from DB in background thread
            List<Item> allItems = db.getAllItems();

            if (allItems.isEmpty()) {
                runOnUiThread(() -> Toast.makeText(this, "No items available. Please add items first.", Toast.LENGTH_LONG).show());
                return;
            }

            // Collect categories
            Set<String> categories = new HashSet<>();
            for (Item it : allItems) {
                categories.add(it.getCategory());
            }
            List<String> catList = new ArrayList<>(categories);
            catList.add(0, "All"); // "All" always on top

            runOnUiThread(() -> {
                // Setup spinner
                ArrayAdapter<String> adapterSp = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, catList);
                adapterSp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spCategories.setAdapter(adapterSp);

                spCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        String selectedCat = catList.get(position);
                        executor.execute(() -> {
                            if (selectedCat.equals("All")) {
                                currentList = db.getAllItems();
                            } else {
                                currentList = db.getItemsByCategory(selectedCat);
                            }

                            runOnUiThread(() -> {
                                adapter = new CategoryItemAdapter(CategoryActivity.this, currentList, CategoryActivity.this);
                                rvItems.setAdapter(adapter);
                            });
                        });
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        // Do nothing
                    }
                });

                // Show all items initially
                adapter = new CategoryItemAdapter(CategoryActivity.this, allItems, CategoryActivity.this);
                rvItems.setAdapter(adapter);
            });
        });
    }

    @Override
    public void onAddToCart(Item item, int qty) {
        if (qty > item.getQuantity()) {
            Toast.makeText(this, "Out of stock", Toast.LENGTH_SHORT).show();
            return;
        }
        CartItem ci = new CartItem(0, item.getId(), item.getName(), item.getImageUri(), item.getPrice(), qty);


        executor.execute(() -> db.addToCart(ci));
        Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show();
    }
}

package com.example.groceryapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.groceryapp.models.Item;

public class AddEditItemActivity extends AppCompatActivity {
    EditText etName, etCategory, etQuantity, etPrice, etImage;
    Button btnSave;
    DBHelper db;
    int editItemId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_item);
        db = new DBHelper(this);

        etName = findViewById(R.id.etName);
        etCategory = findViewById(R.id.etCategory);
        etQuantity = findViewById(R.id.etQuantity);
        etPrice = findViewById(R.id.etPrice);
        etImage = findViewById(R.id.etImage);
        btnSave = findViewById(R.id.btnSave);

        if(getIntent().hasExtra("itemId")){
            editItemId = getIntent().getIntExtra("itemId", -1);
            Item it = db.getItemById(editItemId);
            if(it != null){
                etName.setText(it.getName());
                etCategory.setText(it.getCategory());
                etImage.setText(it.getImageUri());
                etQuantity.setText(String.valueOf(it.getQuantity()));
                etPrice.setText(String.valueOf(it.getPrice()));
            }
        }

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String cat = etCategory.getText().toString().trim();
            String img = etImage.getText().toString().trim();
            String qS = etQuantity.getText().toString().trim();
            String pS = etPrice.getText().toString().trim();

            if(TextUtils.isEmpty(name) || TextUtils.isEmpty(cat) || TextUtils.isEmpty(qS) || TextUtils.isEmpty(pS)){
                Toast.makeText(this, "Fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int qty = Integer.parseInt(qS);
            double price = Double.parseDouble(pS);

            if(editItemId == -1){
                Item item = new Item(0, name, cat, img, qty, price);
                db.addItem(item);
                Toast.makeText(this, "Item added", Toast.LENGTH_SHORT).show();
            } else {
                Item item = new Item(editItemId, name, cat, img, qty, price);
                db.updateItem(item);
                Toast.makeText(this, "Item updated", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}

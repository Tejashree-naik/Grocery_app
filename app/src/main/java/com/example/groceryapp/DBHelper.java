package com.example.groceryapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.groceryapp.models.CartItem;
import com.example.groceryapp.models.Item;
import com.example.groceryapp.models.Payment;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "grocery.db";
    private static final int DATABASE_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE items (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, category TEXT, image TEXT, quantity INTEGER, price REAL)");
        db.execSQL("CREATE TABLE cart (id INTEGER PRIMARY KEY AUTOINCREMENT, item_id INTEGER, quantity INTEGER)");
        db.execSQL("CREATE TABLE payments (id INTEGER PRIMARY KEY AUTOINCREMENT, user TEXT, total REAL, timestamp TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS items");
        db.execSQL("DROP TABLE IF EXISTS cart");
        db.execSQL("DROP TABLE IF EXISTS payments");
        onCreate(db);
    }

    // Add new item
    public void addItem(Item item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", item.getName());
        values.put("category", item.getCategory());
        values.put("image", item.getImageUri());
        values.put("quantity", item.getQuantity());
        values.put("price", item.getPrice());
        db.insert("items", null, values);
        db.close();
    }

    // Update item
    public void updateItem(Item item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", item.getName());
        values.put("category", item.getCategory());
        values.put("image", item.getImageUri());
        values.put("quantity", item.getQuantity());
        values.put("price", item.getPrice());
        db.update("items", values, "id = ?", new String[]{String.valueOf(item.getId())});
        db.close();
    }

    // Get item by ID
    public Item getItemById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("items", new String[]{"id", "name", "category", "image", "quantity", "price"},
                "id = ?", new String[]{String.valueOf(id)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Item item = new Item(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4),
                    cursor.getDouble(5)
            );
            cursor.close();
            db.close();
            return item;
        }

        if (cursor != null) cursor.close();
        db.close();
        return null;
    }

    // Create payment
    public void createPayment(Payment payment) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user", payment.getUser());
        values.put("total", payment.getTotal());
        values.put("timestamp", payment.getTimestamp());
        db.insert("payments", null, values);
        db.close();
    }

    // Get all payments
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT user, total, timestamp FROM payments ORDER BY timestamp DESC", null);

        if (cursor.moveToFirst()) {
            do {
                String user = cursor.getString(0);
                double total = cursor.getDouble(1);
                String timestamp = cursor.getString(2);
                payments.add(new Payment(user, total, timestamp));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return payments;
    }

    // Decrement item quantity after purchase
    public void decrementItemQuantityAfterPurchase() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT item_id, quantity FROM cart", null);
        if (cursor.moveToFirst()) {
            do {
                int itemId = cursor.getInt(0);
                int quantity = cursor.getInt(1);
                db.execSQL("UPDATE items SET quantity = quantity - ? WHERE id = ?", new Object[]{quantity, itemId});
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
    }

    // Clear cart
    public void clearCart() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM cart");
        db.close();
    }

    // Get all cart items
    public List<CartItem> getCartItems() {
        List<CartItem> cart = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT cart.id as cart_id, items.id as item_id, items.name, items.price, cart.quantity, items.image " +
                "FROM cart " +
                "INNER JOIN items ON cart.item_id = items.id";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int cartId = cursor.getInt(cursor.getColumnIndexOrThrow("cart_id"));
                int itemId = cursor.getInt(cursor.getColumnIndexOrThrow("item_id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                int qty = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
                String imageUri = cursor.getString(cursor.getColumnIndexOrThrow("image"));

                CartItem item = new CartItem(cartId, itemId, name, imageUri, price, qty);

                cart.add(item);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return cart;
    }

    // Remove cart item by ID
    public void removeCartItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("cart", "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Get all items
    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String image = cursor.getString(cursor.getColumnIndexOrThrow("image"));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));

                Item item = new Item(id, name, category, image, quantity, price);
                items.add(item);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return items;
    }

    // Get items by category
    public List<Item> getItemsByCategory(String category) {
        List<Item> itemList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                "items",
                new String[]{"id", "name", "category", "image", "quantity", "price"},
                "category = ?",
                new String[]{category},
                null,
                null,
                null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String cat = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String image = cursor.getString(cursor.getColumnIndexOrThrow("image"));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));

                Item item = new Item(id, name, cat, image, quantity, price);
                itemList.add(item);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return itemList;
    }

    // Add item to cart
    public void addToCart(CartItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("item_id", item.getItemId()); // link to product item
        values.put("quantity", item.getQuantity());
        db.insert("cart", null, values);
        db.close();
    }

    // Delete item from items table
    public void deleteItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("items", "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}

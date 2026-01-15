package com.example.groceryapp.models;

public class CartItem {
    private int cartId;   // This is likely what you need
    private int itemId;
    private String name;
    private String imageUri;
    private double price;
    private int quantity;

    public CartItem(int cartId, int itemId, String name, String imageUri, double price, int quantity) {
        this.cartId = cartId;
        this.itemId = itemId;
        this.name = name;
        this.imageUri = imageUri;
        this.price = price;
        this.quantity = quantity;
    }

    public int getCartId() {
        return cartId;
    }

    public int getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public String getImageUri() {
        return imageUri;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}

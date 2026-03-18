package com.company;

public class Order {
    private String mealName ;
    private float price ;
    private int quantity  ;

    public Order (String mealName ,float price , int quantity) {
        this.mealName = mealName ;
        this.price = price ;
        this.quantity = quantity ;
    }
    public String getMealName() {
        return mealName;
    }

    public float getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

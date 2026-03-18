package com.company;
import  java.util.Map ;
import java.util.HashMap ;
public class User {
    private String userName ;
    private Map<String,Order> orders ;
    private int totalOrders ;
    public User (String userName ) {
        this.userName = userName ;
        this.orders = new HashMap<>() ;
        this.totalOrders =0 ;
    }

    public String getUserName() {
        return userName;
    }
    public void addOrder(Order order) {
        String mealName = order.getMealName() ;
        if (orders.containsKey(mealName)){
            Order existingOrder = orders.get(mealName) ;
           existingOrder.setQuantity(existingOrder.getQuantity() + order.getQuantity()) ;
        }
        else {
            orders.put(mealName,order) ;
        }
        totalOrders += order.getQuantity() ;
    }
    public int getTotalOrders () {
        return totalOrders ;
    }
    public double getTotalIncome (){
        double total = 0;
        for(Order order : orders.values()) {
            total += order.getPrice()* order.getQuantity();
            if (TypeOfOrder.delivery.isSelected()) {
                total += 10.00 ;
            }
            if (TypeOfOrder.special.isSelected()){
                total += 20.00 ;
            }
        }
        return  total ;
    }
    public Map<String, Order> getOrders () {
        return orders ;
    }
}

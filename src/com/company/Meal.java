package com.company;

public class Meal {
    private String name  ;
    private  String ingredients ;
    private float price ;
    public Meal (String name , String ingredients , float price) {
        this.name = name ;
        this.ingredients = ingredients ;
        this.price = price ;
    }
    public String getName () {
        return name ;
    }
    public String getIngredients () {
        return  ingredients ;
    }
    public float getPrice () {
        return price;
    }
    @Override
    public String toString () {
        return name + " - Ingredients :" + ingredients + "- price :" + price +"$" ;
    }
    @Override
    public  boolean equals(Object obj) {
        if (this == obj)
            return true ;
        if (!(obj instanceof Meal))
            return false ;
        Meal meal = (Meal) obj ;
        return Float.compare(meal.price , price ) ==0 && name.equals(meal.name) && ingredients.equals(meal.ingredients);
    }
}

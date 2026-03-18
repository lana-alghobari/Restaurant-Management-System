package com.company;
import  java.io.* ;
import  java.util.* ;
public class MealsTxtReader {
    public static Set<Meal> getNewMeals() {
        Set<Meal> newMeals = new HashSet<>() ;
        try (BufferedReader reader  =new BufferedReader(new FileReader("Meals.txt"))) {
            String line ;
            for (int i = 0 ; i<7 ; i ++) {
                reader.readLine() ;
            }
            while ((line = reader.readLine())!= null) {
                String[] parts = line.split("\t") ;
                if (parts.length>=3) {
                    String name = parts[0] ;
                    String ingredients = parts[1] ;
                    float price = Float.parseFloat(parts[2]) ;
                    newMeals.add(new Meal(name , ingredients , price)) ;
                }
            }
        }            catch (IOException ioException) {
            ioException.printStackTrace() ;
        }
        return newMeals ;
    }
}

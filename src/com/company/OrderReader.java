package com.company;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OrderReader {
    static  String file = "src/Orders.csv" ;

    public static void loadOrdersForUser (User user ) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file)) ) {
            String line ;
            while ((line= reader.readLine())!= null ) {
                String parts[] = line.split(",") ;
                if (parts.length== 4 && parts[0].equals(user.getUserName())) {
                    String mealName = parts[1] ;
                    float price = Float.parseFloat(parts[2]) ;
                    int quantity = Integer.parseInt(parts[3]) ;
                    Order order = new Order(mealName , price , quantity) ;
                    user.addOrder(order) ;
                }
            }

        }catch (IOException ioException) {
            ioException.printStackTrace();
            JOptionPane.showMessageDialog(null ,"Somethimg went wrong try again" );
        }
    }
}

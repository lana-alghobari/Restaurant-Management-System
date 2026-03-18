package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NewMeals extends JFrame implements ActionListener {

    static JFrame newMealsFrame  ;
    static JComboBox<Meal> newMealsCombo ;
    static Set<Meal> newMeals ;

    public NewMeals () {

        newMealsFrame = new JFrame("Check our new meals ") ;
        newMeals  = MealsTxtReader.getNewMeals() ;
        newMealsCombo = new JComboBox<Meal>(newMeals.toArray(new Meal[0])) ;
        newMealsCombo.addActionListener(this);
        //--------------------frame settings------------------
        newMealsFrame.setVisible(true);
        newMealsFrame.setLayout(null);
        newMealsFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        newMealsFrame.setSize(420,420);
        newMealsFrame.add(newMealsCombo);
        newMealsFrame.getContentPane().setBackground(new Color(128, 183, 179));
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==newMealsCombo) {
            Meal selectedMeals = (Meal) newMealsCombo.getSelectedItem() ;
            if(selectedMeals != null) {
                String mealName = selectedMeals.getName();
                float price = selectedMeals.getPrice() ;
                int quantity = 1 ;

                MainPage.saveOrders(mealName , price , quantity);
            }
        }
    }
}


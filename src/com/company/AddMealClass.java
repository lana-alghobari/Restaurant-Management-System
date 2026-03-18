package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AddMealClass extends JFrame implements ActionListener {
    static JFrame addMealClass ;
    static JLabel mealName ;
    static JTextField mealNameField ;
    static  JLabel ingredients ;
    static JTextField ingredientsField ;
    static JLabel price ;
    static JTextField priceField ;
    static JButton back ;
    static JButton add ;
    static JPanel contentHolder ;
    static JLabel errorMessage ;
    public AddMealClass () {
        addMealClass = new JFrame("Add Meal ") ;
        mealName = new JLabel("Meal Name :") ;
        mealNameField = new JTextField() ;
        ingredients = new JLabel("Ingredients :") ;
        ingredientsField = new JTextField() ;
        price = new JLabel("Price :") ;
        priceField = new JTextField() ;
        back = new JButton("Back") ;
        add = new JButton("Add") ;
        contentHolder = new JPanel() ;
        errorMessage = new JLabel();
        add.addActionListener(this);
        back.addActionListener(this);

        //-----------------------frame settings-------------------------------
        addMealClass.setLayout(null);
        addMealClass.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addMealClass.setSize(520,450);
        addMealClass.setVisible(true);

        //---------------------buttons and labels Settings-----------------------------
        Font font = new Font("Arial" , Font.PLAIN,16) ;
        mealName.setFont(font);
        ingredients.setFont(font) ;
        price.setFont(font);
        back.setFont(font);
        add.setFont(font);
        errorMessage.setFont(font);

        Color color = new Color(109, 129, 154) ;
        back.setBackground(color);
        add.setBackground(color);
        contentHolder.setBackground(new Color(220, 211, 220));
        addMealClass.getContentPane().setBackground(new Color(81, 118, 116));

        //--------------panel ----------------------
        contentHolder.setLayout(null);
        contentHolder.add(mealName) ;
        contentHolder.add(mealNameField) ;
        contentHolder.add(ingredients) ;
        contentHolder.add(ingredientsField) ;
        contentHolder.add(price) ;
        contentHolder.add(priceField) ;
        contentHolder.add(back) ;
        contentHolder.add(add) ;
        contentHolder.add(errorMessage) ;
        addMealClass.add(contentHolder) ;


        //---------------------bounds ---------------------
        contentHolder.setBounds(50,20,400,300);
        mealName.setBounds(20,20,100,40);
        mealNameField.setBounds(125, 20,100,35);
        ingredients.setBounds(25 , 70,100,40);
        ingredientsField.setBounds(25,110,300,40);
        price.setBounds(25,170,100,40);
        priceField.setBounds(80,170,100,40);
        add.setBounds(320,240,70,40);
        back.setBounds(10,240,70 , 40);
        errorMessage.setBounds(10,250,100,40);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==back) {
            addMealClass.dispose();
        }
        if (e.getSource()==add) {
                String name = mealNameField.getText() ;
                String ingreds = ingredientsField.getText() ;
                float prices = Float.parseFloat(priceField.getText());
                addMeal(name , ingreds , prices);
        }
    }
    private static void addMeal (String name , String ingreds , float prices  ) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Meals.txt", true))) {
            writer.write(name +"\t"+ ingreds + "\t" + prices  + "\t" + 0);
            writer.newLine();
            errorMessage.setForeground(Color.green);
            errorMessage.setText("meal added successfully");
            addMealClass.dispose();
        }
        catch (IOException ioException) {
            ioException.printStackTrace();
            errorMessage.setForeground(Color.RED);
            errorMessage.setText("Your input is invalid");
        }
    }
}


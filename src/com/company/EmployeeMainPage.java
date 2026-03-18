package com.company;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class EmployeeMainPage extends JFrame implements ActionListener {
    static JPanel employee ;
    static JLabel helloName ;
    static JButton ordersToday ;
    static JButton mostRequested ;
    static JButton dailyIncome ;
    static JButton regularCostumer ;
    static JButton addMeal ;
    static JButton removeMeal ;
    static JButton editMeal ;
    static JButton showCurrentOrdersState ;
    public EmployeeMainPage () {
        JFrame EmployeeMain = new JFrame("Employees Only") ;

        //-----------------frame settings-----------------------
        EmployeeMain.setLayout(null);
        EmployeeMain.setVisible(true);
        EmployeeMain.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        EmployeeMain.setSize(750,750);


        //-----------------------------------------------------------------------------
        helloName = new JLabel("Hey, Feel free to choose what to do"); //remember to fill with the name from the login page
        ordersToday = new JButton("Number of orders today") ;
        mostRequested = new JButton("Most requested") ;
        dailyIncome = new JButton("Today's income") ;
        regularCostumer = new JButton("Regular costumer") ;
        addMeal = new JButton("Add meal") ;
        removeMeal =  new JButton("Remove meal") ;
        editMeal = new JButton("Edit meal") ;
        showCurrentOrdersState = new JButton("Show current order states") ;
        employee = new JPanel() ;
        addMeal.addActionListener(this);
        //--------------------------------Buttons Editing -------------------------------------
        ordersToday.setFocusable(false);
        mostRequested.setFocusable(false);
        dailyIncome.setFocusable(false);
        regularCostumer.setFocusable(false);
        addMeal.setFocusable(false);
        removeMeal.setFocusable(false);
        editMeal.setFocusable(false);
        showCurrentOrdersState.setFocusable(false);

        Border border = BorderFactory.createEtchedBorder() ;
        ordersToday.setBorder(border);
        mostRequested.setBorder(border);
        dailyIncome.setBorder(border);
        regularCostumer.setBorder(border);
        addMeal.setBorder(border);
        removeMeal.setBorder(border);
        editMeal.setBorder(border);
        showCurrentOrdersState.setBorder(border);

        Font font = new Font("Arial" , Font.BOLD , 18) ;
        Font fontName = new Font("Arial" , Font.BOLD , 16) ;
        ordersToday.setFont(font);
        mostRequested.setFont(font);
        dailyIncome.setFont(font);
        regularCostumer.setFont(font);
        addMeal.setFont(font);
        removeMeal.setFont(font);
        editMeal.setFont(font);
        helloName.setFont(fontName);
        showCurrentOrdersState.setFont(font);

        Color color = new Color(109, 129, 154) ;
        ordersToday.setBackground(color);
        mostRequested.setBackground(color);
        dailyIncome.setBackground(color);
        regularCostumer.setBackground(color);
        addMeal.setBackground(color);
        removeMeal.setBackground(color);
        editMeal.setBackground(color);
        showCurrentOrdersState.setBackground(color);
        employee.setBackground(new Color(220, 211, 220));
        EmployeeMain.getContentPane().setBackground(new Color(81, 118, 116));

        //----------panel------------------
        employee.setLayout(null);
        employee.add(helloName);
        employee.add(ordersToday);
        employee.add(mostRequested);
        employee.add(dailyIncome);
        employee.add(regularCostumer);
        employee.add(addMeal);
        employee.add(removeMeal);
        employee.add(editMeal);
        employee.add(showCurrentOrdersState) ;

        EmployeeMain.add(employee) ;

        //----------------set bounds--------------------
        helloName.setBounds(40,10,300,40);
        employee.setBounds(200,100,350,465);
        ordersToday.setBounds(25,60,300,40);
        mostRequested.setBounds(25,110,300,40);
        dailyIncome.setBounds(25,160,300,40);
        regularCostumer.setBounds(25,210,300,40);
        addMeal.setBounds(25,260,300,40);
        removeMeal.setBounds(25,310,300,40);
        editMeal.setBounds(25,360,300,40);
        showCurrentOrdersState.setBounds(25, 410,300,40);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==addMeal) {
            AddMealClass addMealClass = new AddMealClass() ;
        }
    }
}


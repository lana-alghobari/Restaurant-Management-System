package com.company;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class UserRole {
    public UserRole() {
        String[] options = {"Employee" ,"Customer"} ;
        int choice = JOptionPane.showOptionDialog(null , "Are you an Employee or a Customer?" , "User Role Selection" , JOptionPane.DEFAULT_OPTION , JOptionPane.QUESTION_MESSAGE , null , options , options[0]) ;
        if (choice == 0) {
            String code = JOptionPane.showInputDialog("Please enter your employee code :" ) ;
            if (code!= null && validateCode(code)) {
                EmployeeMainPage employeeMainPage = new EmployeeMainPage() ;
            }else {
                JOptionPane.showMessageDialog(null , "Invalid code , Access denied .");
            }
        }
        else if (choice==1) {

        }

    }
    private static boolean validateCode (String code) {
        String file = "src/Employee.csv" ;
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line ;
            while ((line= reader.readLine())!=null) {
            String [] info = line.split(",") ;
                if (info[2] .equals(code)) {
                    return true ;
                }
            }

        }catch (IOException ioException) {
            ioException.printStackTrace();
        }
        return false ;
    }
}

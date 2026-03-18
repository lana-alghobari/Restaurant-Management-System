package com.company;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Payment extends JFrame implements ActionListener {
    static   JFrame paymentMainPage ;
    static JPanel contentHolder ;
    static  JLabel payment ;
    static JLabel  creditInfo ;
    static JButton cash ;
    static JLabel tip ;
    static JButton tip0 ;
    static JTextField creditCardInfo ;
    static JButton tip5 ;
    static JButton tip10 ;
    static JButton confirm ;
    static JButton back ;

    public Payment () {

        paymentMainPage = new JFrame("Payment") ;

        contentHolder = new JPanel() ;
        payment = new JLabel("Pay with card :") ;
        creditInfo = new JLabel("Card Number :") ;
        creditCardInfo = new JTextField() ;
        tip = new JLabel("Do you want to tip? ") ;
        tip0 = new JButton("0") ;
        tip5 = new JButton("5%") ;
        tip10 = new JButton("10%") ;
        cash = new JButton("Cash") ;
        confirm = new JButton("Confirm") ;
        back = new JButton("Back") ;
        confirm.addActionListener(this);
        back.addActionListener(this);

        //---------------frame ----------------------------
        paymentMainPage.setLayout(null);
        paymentMainPage.setVisible(true);
        paymentMainPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        paymentMainPage.setSize(720,600);
        paymentMainPage.getContentPane().setBackground(new Color(107, 155, 152));
        contentHolder.setBackground(new Color(220, 211, 220));

        //--------------button settings ------------------------------
        tip0.setFocusable(false);
        tip5.setFocusable(false);
        tip10.setFocusable(false);
        cash.setFocusable(false);
        back.setFocusable(false);
        confirm.setFocusable(false);

        Color color = new Color(146, 179, 209) ;
        tip0.setBackground(color);
        tip5.setBackground(color);
        tip10.setBackground(color);
        cash.setBackground(color);
        back.setBackground(color);
        confirm.setBackground(color);

        Font labelsFont = new Font("Arial" , Font.PLAIN , 18) ;
        Font font = new Font("Arial" , Font.PLAIN , 16) ;
        tip0.setFont(font);
        tip5.setFont(font);
        tip10.setFont(font);
        cash.setFont(font);
        back.setFont(font);
        confirm.setFont(font);

        payment.setFont(labelsFont);
        creditInfo.setFont(labelsFont);
        tip.setFont(labelsFont);

        Border border = BorderFactory.createEtchedBorder() ;
        tip0.setBorder(border);
        tip5.setBorder(border);
        tip10.setBorder(border);
        cash.setBorder(border);
        back.setBorder(border);
        confirm.setBorder(border);


        //------------------add-----------------
        paymentMainPage.add(contentHolder) ;
        paymentMainPage.add(back) ;
        paymentMainPage.add(confirm) ;

        contentHolder.add(payment) ;
        contentHolder.add(creditCardInfo) ;
        contentHolder.add(creditInfo) ;
        contentHolder.add(tip) ;
        contentHolder.add(tip0) ;
        contentHolder.add(tip5);
        contentHolder.add(tip10) ;
        contentHolder.add(cash) ;


        //-------------------Bounds-----------------------------
        contentHolder.setBounds(100,30,500,450);
        payment.setBounds(30,15,200,40);
        creditInfo.setBounds(30,60,200,40);
        creditCardInfo.setBounds(30,100,300,40);
        tip.setBounds(170,160,200,40);
        tip0.setBounds(220,200,70,40);
        tip5.setBounds(220,250,70,40);
        tip10.setBounds(220,300,70,40);
        cash.setBounds(380,360,100,40);
        back.setBounds(40,500,90,40);
        confirm.setBounds(580,500,90,40);
        contentHolder.setLayout(null);





    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==back) {
            paymentMainPage.dispose () ;
        }
        if (e.getSource()==tip5) {
           MainPage.totalPrice = (float) (MainPage.totalPrice *0.05) + MainPage.totalPrice;
        }
        if (e.getSource()==tip10){
            MainPage.totalPrice = (float) (MainPage.totalPrice *0.1) + MainPage.totalPrice;
        }
        if (e.getSource()==confirm) {
            String message = "The final price is : $" + String.format("%2f" , MainPage.totalPrice) + "\nDo you want to confirm the payment ?";
            int choice = JOptionPane.showConfirmDialog(paymentMainPage, message,"Confirm Payment " ,JOptionPane.YES_NO_OPTION) ;
            if (choice== JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(paymentMainPage , "Payment confirm ! please wait until your order is ready"  );
            }
            paymentMainPage.dispose();
        }
    }
}
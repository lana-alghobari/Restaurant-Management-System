package com.company;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TypeOfOrder extends JFrame implements ActionListener {
    static JFrame orderTypes ;
    static JPanel contentHolder ;
    static  JRadioButton inDoor ;
    static JRadioButton delivery ;
    static JRadioButton special ;
    static JButton back ;
    static JButton confirm ;
    public TypeOfOrder () {
        orderTypes = new JFrame("Choose your order type ") ;
        contentHolder = new JPanel() ;
        inDoor = new JRadioButton("Indoor Order") ;
        delivery = new JRadioButton("Delivery Order ") ;
        special = new JRadioButton("Special Order") ;
        ButtonGroup group = new ButtonGroup() ;
        group.add(inDoor);
        group.add(delivery);
        group.add(special);
        back = new JButton("Back") ;
        confirm = new JButton("Confirm") ;
        back.addActionListener(this);
        confirm.addActionListener(this);

        //------------------holder----------------------------
        contentHolder.add(inDoor) ;
        contentHolder.add(delivery) ;
        contentHolder.add(special) ;
        orderTypes.add(contentHolder) ;
        orderTypes.add(back) ;
        orderTypes.add(confirm) ;

        //----------------frame settings ----------------------
        orderTypes.setLayout(null);
        orderTypes.setSize(400,380);
        orderTypes.setVisible(true);
        orderTypes.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        orderTypes.getContentPane().setBackground(new Color(107, 155, 152));
        contentHolder.setBackground(new Color(220, 211, 220));

        //------------------bounds----------------------
        contentHolder.setLayout(null);
        inDoor.setBounds(45,20,200,40);
        delivery.setBounds(45,70,200,40);
        special.setBounds(45,120,200,40);

        //-----------frame bounds-----------------
        contentHolder.setBounds(40,30,300,180);
        back.setBounds(20,235 , 60,40);
        confirm.setBounds(300,235 , 70,40);

        //----------------buttons editing------------------
        Color color = new Color(146, 179, 209) ;
        inDoor.setBackground(color);
        delivery.setBackground(color);
        special.setBackground(color);
        back.setBackground(color);
        confirm.setBackground(color);

        Border border = BorderFactory.createEtchedBorder() ;
        inDoor.setBorder(border);
        delivery.setBorder(border);
        special.setBorder(border);
        confirm.setBorder(border);
        back.setBorder(border);

        Font font = new Font("Arial" , Font.PLAIN , 16) ;
        inDoor.setFont(font);
        delivery.setFont(font);
        special.setFont(font);
        confirm.setFont(font);
        back.setFont(font);

        inDoor.setFocusable(false);
        delivery.setFocusable(false);
        special.setFocusable(false);
        confirm.setFocusable(false);
        back.setFocusable(false);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==back) {
            orderTypes.dispose();
        }
        if (e.getSource()==confirm) {
            if (delivery.isSelected()) {
                MainPage.totalPrice += 10.00 ;
            }
            if (special.isSelected()) {
                MainPage.totalPrice+=20.00 ;
            }
            Payment payment = new Payment() ;
        }
    }
}

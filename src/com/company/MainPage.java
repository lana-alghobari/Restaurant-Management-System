package com.company;
import java.awt.* ;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class MainPage extends JFrame implements ActionListener {

    //-------------pizza------------------
    static ImageIcon pizzaImage ;
    static JPanel pizza ;
    static JLabel pizzaPhoto ;
    static JLabel pizzaName ;
    static JLabel pizzaIngredients ;
    static JLabel pizzaPrice ;
    static JButton addPizza ;
    static JLabel numberOfPizza ;
    static int pizzaCounter =0 ;
    static JButton addOnePizza ;
    static JButton removeOnePizza ;
    //----------------------Shawarma-------------------
    static ImageIcon shawarmaImage ;
    static JPanel shawarma ;
    static JLabel shawarmaPhoto ;
    static JLabel shawarmaName ;
    static JLabel shawarmaIngredients ;
    static JLabel shawarmaPrice ;
    static JButton addShawarma ;
    static JLabel numberOfShawarma ;
    static int shawarmaCounter =0 ;
    static JButton addOneShawarma ;
    static JButton removeOneShawarma ;
    //----------------------burger------------------------
    static ImageIcon burgerImage ;
    static JPanel burger ;
    static JLabel burgerPhoto ;
    static  JLabel burgerName ;
    static JLabel burgerIngredients ;
    static JLabel burgerPrice ;
    static JButton addBurger ;
    static JLabel numberOfBurger ;
    static int burgerCounter =0 ;
    static JButton addOneBurger ;
    static JButton removeOneBurger ;
    //------------------hotdog-----------------
    static ImageIcon hotdogImage ;
    static JPanel hotdog ;
    static JLabel hotdogPhoto;
    static JLabel hotdogName ;
    static JLabel hotdogIngredients ;
    static JLabel hotdogPrice ;
    static JButton addHotdog ;
    static JLabel numberOfHotdog ;
    static int hotdogCounter =0 ;
    static JButton addOneHotdog ;
    static JButton removeOneHotdog ;
    //------------------spaghetti ------------------
    static ImageIcon spaghettiImage ;
    static JPanel spaghetti ;
    static JLabel spaghettiPhoto ;
    static JLabel spaghettiName ;
    static JLabel spaghettiIngredients ;
    static JLabel spaghettiPrice ;
    static JButton addSpaghetti ;
    static JLabel numberOfSpaghetti ;
    static int spaghettiCounter =0 ;
    static JButton addOneSpaghetti ;
    static JButton removeOneSpaghetti ;
    //----------------Garlicbread----------------
    static ImageIcon garlicbreadImage ;
    static JPanel garlicbread ;
    static JLabel garlicbreadPhoto ;
    static JLabel garlicbreadName ;
    static JLabel garlicbreadIngredients ;
    static JLabel garlicbreadPrice ;
    static JButton addGarlicbread ;
    static JLabel numberOfGarlicbread ;
    static int garlicbreadCounter =0 ;
    static JButton addOneGarlicbread ;
    static JButton removeOneGarlicbread ;
    //---------------Orders ---------------------
    static JPanel orders ;
    static JLabel thisIsWhatYouOrdered ;
    static JPanel allOrders ;
    static JButton done  ;
    static JLabel pizzaOrder ;
    static JLabel burgerOrder ;
    static JLabel shawarmaOrder ;
    static JLabel spaghettiOrder ;
    static JLabel hotdogOrder ;
    static JLabel garlicbreadOrder ;
    static JLabel bar ;
    static JLabel total ;
    static float totalPrice= 0.0F;

    //-------------------------extras -----------------
    static JPanel extras ;
    static JButton newMeals ;
    static  User user ;
    static int currentQuantity = 1;
    public MainPage (User user ) {
        this.user = user ;
        JFrame mainPage = new JFrame("Place your Order") ;

        //-----------------pizza-----------------
        pizzaImage = new ImageIcon("Pizza.jpg") ;
        pizza = new JPanel() ;
        pizzaPhoto = new JLabel(pizzaImage) ;
        pizzaPhoto.setIcon(pizzaImage);
        pizza.setOpaque(true);
        pizzaName = new JLabel("Pizza") ;
        pizzaIngredients = new JLabel("Ingredients : dough , sauce , cheese , toppings. ") ;
        pizzaPrice = new JLabel("14.99 USD") ;
        addPizza = new JButton("ADD") ;
        numberOfPizza = new JLabel("0") ;
        addOnePizza = new JButton("+") ;
        removeOnePizza = new JButton("-") ;
        addOnePizza.addActionListener(this);
        removeOnePizza.addActionListener(this);
        addPizza.addActionListener(this);
        //----------------shawarma--------------------
        shawarmaImage = new ImageIcon("Shawarma.jpg") ;
        shawarma = new JPanel() ;
        shawarmaPhoto = new JLabel(shawarmaImage) ;
        shawarma.setOpaque(true);
        shawarmaName = new JLabel("Shawarma") ;
        shawarmaIngredients = new JLabel("Ingredients : bread , shawarma , garlic , pickles . ") ;
        shawarmaPrice = new JLabel("14.99 USD") ;
        addShawarma = new JButton("ADD") ;
        numberOfShawarma = new JLabel("0") ;
        addOneShawarma = new JButton("+") ;
        removeOneShawarma = new JButton("-") ;
        addOneShawarma.addActionListener(this);
        removeOneShawarma.addActionListener(this);
        addShawarma.addActionListener(this);
        //--------------Burger-------------------
        burgerImage = new ImageIcon("Burger.jpg") ;
        burger = new JPanel() ;
        burgerPhoto = new JLabel(burgerImage) ;
        burger.setOpaque(true);
        burgerName = new JLabel("Burger") ;
        burgerIngredients = new JLabel("Ingredients : buns , meat , lettuce , pickles , sauces . ") ;
        burgerPrice = new JLabel("5.99 USD") ;
        addBurger = new JButton("ADD") ;
        numberOfBurger = new JLabel("0") ;
        addOneBurger = new JButton("+") ;
        removeOneBurger = new JButton("-") ;
        addOneBurger.addActionListener(this);
        removeOneBurger.addActionListener(this);
        addBurger.addActionListener(this);
        //-------------Hotdog--------------------
        hotdogImage = new ImageIcon("Hotdog.jpg") ;
        hotdog = new JPanel() ;
        hotdogPhoto = new JLabel(hotdogImage) ;
        hotdog.setOpaque(true);
        hotdogName = new JLabel("Hotdog") ;
        hotdogIngredients = new JLabel("Ingredients : buns , hotdog , cheese , lettuce . ") ;
        hotdogPrice = new JLabel("5.99 USD") ;
        addHotdog = new JButton("ADD") ;
        numberOfHotdog = new JLabel("0") ;
        addOneHotdog = new JButton("+") ;
        removeOneHotdog = new JButton("-") ;
        addOneHotdog.addActionListener(this);
        removeOneHotdog.addActionListener(this);
        addHotdog.addActionListener(this);
        //------------------spaghetti-------------
        spaghettiImage = new ImageIcon("Spaghetti.jpg") ;
        spaghetti = new JPanel() ;
        spaghettiPhoto = new JLabel(spaghettiImage) ;
        spaghetti.setOpaque(true);
        spaghettiName = new JLabel("Spaghetti") ;
        spaghettiIngredients = new JLabel("Ingredients : spaghetti , sauce , cheese . ") ;
        spaghettiPrice = new JLabel("7.99 USD") ;
        addSpaghetti = new JButton("ADD") ;
        numberOfSpaghetti = new JLabel("0") ;
        addOneSpaghetti = new JButton("+") ;
        removeOneSpaghetti = new JButton("-") ;
        addOneSpaghetti.addActionListener(this);
        removeOneSpaghetti.addActionListener(this);
        addSpaghetti.addActionListener(this);
        //------------------garlicBread------------------
        garlicbreadImage = new ImageIcon("Garlicbread.jpg") ;
        garlicbread = new JPanel() ;
        garlicbreadPhoto = new JLabel(garlicbreadImage) ;
        garlicbread.setOpaque(true);
        garlicbreadName = new JLabel("Garlic Bread") ;
        garlicbreadIngredients = new JLabel("Ingredients : dough , garlic , cheese , toppings. ") ;
        garlicbreadPrice = new JLabel("2.99 USD") ;
        addGarlicbread = new JButton("ADD") ;
        numberOfGarlicbread = new JLabel("0") ;
        addOneGarlicbread = new JButton("+") ;
        removeOneGarlicbread = new JButton("-") ;
        addOneGarlicbread.addActionListener(this);
        removeOneGarlicbread.addActionListener(this);
        addGarlicbread.addActionListener(this);
        //-----------------Orders---------------------
        orders = new JPanel() ;
        orders.setOpaque(true);
        thisIsWhatYouOrdered = new JLabel("This is what you ordered so far :") ;
        allOrders = new JPanel() ;
        done = new JButton("Done!" ) ;
        done.addActionListener(this);
        pizzaOrder = new JLabel("You ordered 0 pizza(s)") ;
        shawarmaOrder = new JLabel("You ordered 0 shawarma(s) ") ;
        burgerOrder = new JLabel("You ordered 0 burger(s)") ;
        spaghettiOrder = new JLabel("You ordered 0 spaghetti(s)") ;
        hotdogOrder = new JLabel("You ordered 0 hotDog(s)" ) ;
        garlicbreadOrder = new JLabel("You ordered 0 garlic Bread(s)") ;
        bar = new JLabel("__________________________") ;
        total = new JLabel("Total : 00.00") ;
        done.addActionListener(this);

        //----------new Meals ----------------
        extras= new JPanel() ;
        newMeals = new JButton("New Meals ") ;
        newMeals.addActionListener(this);


        //image JButton add jlabel price jlabel components
        //delivery panels
        //--------------frame-----------------
        mainPage.setSize(1920 , 1500) ;
        mainPage.setLayout(null);
        // mainPage.getContentPane().setBackground(new Color(135, 35, 45));
        mainPage.getContentPane().setBackground(new Color(81, 118, 116));
        mainPage.setVisible(true);
        mainPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //--------------------button editing----------------
        addPizza.setFocusable(false);
        addOnePizza.setFocusable(false);
        removeOnePizza.setFocusable(false);
        addShawarma.setFocusable(false);
        addOneShawarma.setFocusable(false);
        removeOneShawarma.setFocusable(false);
        addBurger.setFocusable(false);
        addOneBurger.setFocusable(false);
        removeOneBurger.setFocusable(false);
        addSpaghetti.setFocusable(false);
        addOneSpaghetti.setFocusable(false);
        removeOneSpaghetti.setFocusable(false);
        addHotdog.setFocusable(false);
        addOneHotdog.setFocusable(false);
        removeOneHotdog.setFocusable(false);
        addGarlicbread.setFocusable(false);
        addOneGarlicbread.setFocusable(false);
        removeOneGarlicbread.setFocusable(false);
        done.setFocusable(false);
        newMeals.setFocusable(false);


        Border border = BorderFactory.createEtchedBorder() ;
        addPizza.setBorder(border);
        addOnePizza.setBorder(border);
        removeOnePizza.setBorder(border);
        addShawarma.setBorder(border);
        addOneShawarma.setBorder(border);
        removeOneShawarma.setBorder(border);
        addBurger.setBorder(border);
        addOneBurger.setBorder(border);
        removeOneBurger.setBorder(border);
        addSpaghetti.setBorder(border);
        addOneSpaghetti.setBorder(border);
        removeOneSpaghetti.setBorder(border);
        addHotdog.setBorder(border);
        addOneHotdog.setBorder(border);
        removeOneHotdog.setBorder(border);
        addGarlicbread.setBorder(border);
        addOneGarlicbread.setBorder(border);
        removeOneGarlicbread.setBorder(border);
        done.setBorder(border);
        newMeals.setBorder(border);

        addPizza.setBackground(new Color(118, 179, 177));
        addOnePizza.setBackground(new Color(118, 179, 177));
        removeOnePizza.setBackground(new Color(118, 179, 177));
        addShawarma.setBackground(new Color(118, 179, 177));
        addOneShawarma.setBackground(new Color(118, 179, 177));
        removeOneShawarma.setBackground(new Color(118, 179, 177));
        addBurger.setBackground(new Color(118, 179, 177));
        addOneBurger.setBackground(new Color(118, 179, 177));
        removeOneBurger.setBackground(new Color(118, 179, 177));
        addSpaghetti.setBackground(new Color(118, 179, 177));
        addOneSpaghetti.setBackground(new Color(118, 179, 177));
        removeOneSpaghetti.setBackground(new Color(118, 179, 177));
        addHotdog.setBackground(new Color(118, 179, 177));
        addOneHotdog.setBackground(new Color(118, 179, 177));
        removeOneHotdog.setBackground(new Color(118, 179, 177));
        addGarlicbread.setBackground(new Color(118, 179, 177));
        addOneGarlicbread.setBackground(new Color(118, 179, 177));
        removeOneGarlicbread.setBackground(new Color(118, 179, 177));
        done.setBackground(new Color(118, 179, 177));
        newMeals.setBackground(new Color(118,179,177));
        //--------------Panel adding-----------------
        pizza.add(pizzaPhoto) ;
        pizza.add(pizzaName);
        pizza.add(pizzaIngredients) ;
        pizza.add(pizzaPrice) ;
        pizza.add(addPizza) ;
        pizza.add(numberOfPizza) ;
        pizza.add(addOnePizza) ;
        pizza.add(removeOnePizza) ;

        shawarma.add(shawarmaPhoto) ;
        shawarma.add(shawarmaName) ;
        shawarma.add(shawarmaIngredients) ;
        shawarma.add(shawarmaPrice) ;
        shawarma.add(addShawarma) ;
        shawarma.add(numberOfShawarma) ;
        shawarma.add(addOneShawarma) ;
        shawarma.add(removeOneShawarma) ;

        burger.add(burgerPhoto) ;
        burger.add(burgerName);
        burger.add(burgerIngredients) ;
        burger.add(burgerPrice) ;
        burger.add(addBurger) ;
        burger.add(numberOfBurger) ;
        burger.add(addOneBurger) ;
        burger.add(removeOneBurger) ;

        hotdog.add(hotdogPhoto) ;
        hotdog.add(hotdogName);
        hotdog.add(hotdogIngredients) ;
        hotdog.add(hotdogPrice) ;
        hotdog.add(addHotdog) ;
        hotdog.add(numberOfHotdog) ;
        hotdog.add(addOneHotdog) ;
        hotdog.add(removeOneHotdog) ;

        spaghetti.add(spaghettiPhoto) ;
        spaghetti.add(spaghettiName);
        spaghetti.add(spaghettiIngredients) ;
        spaghetti.add(spaghettiPrice) ;
        spaghetti.add(addSpaghetti) ;
        spaghetti.add(numberOfSpaghetti) ;
        spaghetti.add(addOneSpaghetti) ;
        spaghetti.add(removeOneSpaghetti) ;

        garlicbread.add(garlicbreadPhoto) ;
        garlicbread.add(garlicbreadName);
        garlicbread.add(garlicbreadIngredients) ;
        garlicbread.add(garlicbreadPrice) ;
        garlicbread.add(addGarlicbread) ;
        garlicbread.add(numberOfGarlicbread) ;
        garlicbread.add(addOneGarlicbread) ;
        garlicbread.add(removeOneGarlicbread) ;

        orders.add(thisIsWhatYouOrdered) ;
        orders.add(allOrders) ;
        orders.add(done);
        allOrders.add(pizzaOrder);
        allOrders.add(shawarmaOrder);
        allOrders.add(burgerOrder) ;
        allOrders.add(spaghettiOrder);
        allOrders.add(hotdogOrder);
        allOrders.add(garlicbreadOrder);
        allOrders.add(bar) ;
        allOrders.add(total) ;

        extras.add(newMeals) ;
        //-------------frame adding---------------
        mainPage.add(pizza);
        mainPage.add(shawarma);
        mainPage.add(burger) ;
        mainPage.add(hotdog) ;
        mainPage.add(spaghetti) ;
        mainPage.add(garlicbread) ;
        mainPage.add(orders) ;
        mainPage.add(extras) ;
        //--------------Panel Bounds--------------

        pizzaPhoto.setBounds(0,0,500,150);
        pizzaName.setBounds(10,170 , 100,40);
        pizzaIngredients.setBounds(10,200,400,40);
        pizzaPrice.setBounds(10,235,100,40 );
        addPizza.setBounds(400,250,70,40);
        numberOfPizza.setBounds(330 , 250 , 20 , 40 );
        addOnePizza.setBounds(350 , 250 , 50 , 20 );
        removeOnePizza.setBounds(350 ,270 , 50 , 20  );
        pizza.setLayout(null);

        shawarmaPhoto.setBounds(0,0,500,150);
        shawarmaName.setBounds(10,170 , 200,40);
        shawarmaIngredients.setBounds(10,200,400,40);
        shawarmaPrice.setBounds(10,235,100,40);
        addShawarma.setBounds(400,250,70,40);
        numberOfShawarma.setBounds(330 , 250 , 20 , 40 );
        addOneShawarma.setBounds(350 , 250 , 50 , 20 );
        removeOneShawarma.setBounds(350 ,270 , 50 , 20  );
        shawarma.setLayout(null);

        burgerPhoto.setBounds(0,0 , 500 , 150);
        burgerName.setBounds(10,170 , 100,40);
        burgerIngredients.setBounds(10,200,400,40);
        burgerPrice.setBounds(10,235,100,40);
        addBurger.setBounds(400,250,70,40);
        numberOfBurger.setBounds(330 , 250 , 20 , 40 );
        addOneBurger.setBounds(350 , 250 , 50 , 20 );
        removeOneBurger.setBounds(350 ,270 , 50 , 20  );
        burger.setLayout(null);

        hotdogPhoto.setBounds(0,0 , 500 , 150);
        hotdogName.setBounds(10,170 , 100,40);
        hotdogIngredients.setBounds(10,200,400,40);
        hotdogPrice.setBounds(10,235,100,40);
        addHotdog.setBounds(400,250,70,40);
        numberOfHotdog.setBounds(330 , 250 , 20 , 40 );
        addOneHotdog.setBounds(350 , 250 , 50 , 20 );
        removeOneHotdog.setBounds(350 ,270 , 50 , 20  );
        hotdog.setLayout(null);

        spaghettiPhoto.setBounds(0,0 , 500 , 150);
        spaghettiName.setBounds(10,170 , 200,40);
        spaghettiIngredients.setBounds(10,200,400,40);
        spaghettiPrice.setBounds(10,235,100,40);
        addSpaghetti.setBounds(400,250,70,40);
        numberOfSpaghetti.setBounds(330 , 250 , 20 , 40 );
        addOneSpaghetti.setBounds(350 , 250 , 50 , 20 );
        removeOneSpaghetti.setBounds(350 ,270 , 50 , 20  );
        spaghetti.setLayout(null);

        garlicbreadPhoto.setBounds(0,0 , 500 , 150);
        garlicbreadName.setBounds(10,170 , 250,40);
        garlicbreadIngredients.setBounds(10,200,400,40);
        garlicbreadPrice.setBounds(10,235,100,40);
        addGarlicbread.setBounds(400,250,70,40);
        numberOfGarlicbread.setBounds(330 , 250 , 20 , 40 );
        addOneGarlicbread.setBounds(350 , 250 , 50 , 20 );
        removeOneGarlicbread.setBounds(350 ,270 , 50 , 20  );
        garlicbread.setLayout(null);

        thisIsWhatYouOrdered.setBounds(100 , 10,300,40);
        allOrders.setBounds(100,50,300,160);
        done.setBounds(410,180,65,40);
        pizzaOrder.setBounds(10 , 10 , 300 , 20);
        shawarmaOrder.setBounds(10,30,300,20);
        burgerOrder.setBounds(10,50,300,20);
        spaghettiOrder.setBounds(10,70,300,20);
        hotdogOrder.setBounds(10,90,300,20);
        garlicbreadOrder.setBounds(10,110,300,20);
        bar.setBounds(10,130,300,10);
        total.setBounds(10,140,300,20) ;
        orders.setLayout(null);
        allOrders.setLayout(null);

        newMeals.setBounds(190,20,120,40);
        extras.setLayout(null);
        //--------------frame Bounds----------------
        pizza.setBounds(20,20 , 500,300);
        shawarma.setBounds(560 , 20 , 500 , 300);
        burger.setBounds(1100 , 20 , 500 , 300 );
        spaghetti.setBounds(20 , 350,500,300);
        hotdog.setBounds(560 , 350 ,500,300 );
        garlicbread.setBounds(1100,350 , 500 , 300 );
        orders.setBounds(20 , 670 , 500,240);
        extras.setBounds(560 , 670 , 500 , 240) ;
        //------------Colors-------------------
        pizza.setBackground(new Color(210, 219, 107));
        shawarma.setBackground(new Color(210, 219, 107));
        burger.setBackground(new Color(210, 219, 107));
        spaghetti.setBackground(new Color(210, 219, 107));
        hotdog.setBackground(new Color(210, 219, 107));
        garlicbread.setBackground(new Color(210, 219, 107));
        orders.setBackground(new Color(210,219,107));
        allOrders.setBackground(new Color(200, 212, 230));
        extras.setBackground(new Color(210,219,107));
        //------------------fonts-----------------------
        Font nameFont = new Font("Consolas" , Font.BOLD , 24) ;
        Font ingredientFont = new Font("Comic Sans MS" , Font.PLAIN , 16) ;
        Font priceFont = new Font("Comic Sans MS" , Font.BOLD , 18) ;
        Font addFont = new Font("Consolas" , Font.BOLD , 16) ;
        pizzaName.setFont(nameFont);
        pizzaIngredients.setFont(ingredientFont);
        pizzaPrice.setFont(priceFont);
        addPizza.setFont(addFont);

        shawarmaName.setFont(nameFont);
        shawarmaIngredients.setFont(ingredientFont);
        shawarmaPrice.setFont(priceFont);
        addShawarma.setFont(addFont);

        burgerName.setFont(nameFont);
        burgerIngredients.setFont(ingredientFont);
        burgerPrice.setFont(priceFont);
        addBurger.setFont(addFont);

        spaghettiName.setFont(nameFont);
        spaghettiIngredients.setFont(ingredientFont);
        spaghettiPrice.setFont(priceFont);
        addSpaghetti.setFont(addFont);

        hotdogName.setFont(nameFont);
        hotdogIngredients.setFont(ingredientFont);
        hotdogPrice.setFont(priceFont);
        addHotdog.setFont(addFont);

        garlicbreadName.setFont(nameFont);
        garlicbreadIngredients.setFont(ingredientFont);
        garlicbreadPrice.setFont(priceFont);
        addGarlicbread.setFont(addFont);

        thisIsWhatYouOrdered.setFont(priceFont);
        allOrders.setFont(ingredientFont);
        done.setFont(addFont);
        pizzaOrder.setFont(ingredientFont);
        shawarmaOrder.setFont(ingredientFont);
        burgerOrder.setFont(ingredientFont);
        spaghettiOrder.setFont(ingredientFont);
        hotdogOrder.setFont(ingredientFont);
        garlicbreadOrder.setFont(ingredientFont);
        bar.setFont(addFont);
        total.setFont(addFont);

        newMeals.setFont(addFont);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==addOnePizza) {
            numberOfPizza.setText(" " + (++pizzaCounter));
        }
        else if (e.getSource()==removeOnePizza) {
            if (pizzaCounter>0)
                numberOfPizza.setText("" + (--pizzaCounter));
        }
        if (e.getSource()==addOneShawarma) {
            numberOfShawarma.setText("" + (++shawarmaCounter)) ;
        }
        else if (e.getSource()==removeOneShawarma) {
            if (shawarmaCounter>0)
                numberOfShawarma.setText("" + (--shawarmaCounter));
        }
        if (e.getSource()==addOneBurger) {
            numberOfBurger.setText("" + (++burgerCounter));
        }
        else if (e.getSource()==removeOneBurger) {
            if (burgerCounter>0)
                numberOfBurger.setText("" + (--burgerCounter));
        }
        if (e.getSource()==addOneSpaghetti) {
            numberOfSpaghetti.setText("" + (++spaghettiCounter));
        }
        else if (e.getSource()==removeOneSpaghetti) {
            if (spaghettiCounter>0)
                numberOfSpaghetti.setText("" + (--spaghettiCounter));
        }
        if (e.getSource()==addOneHotdog) {
            numberOfHotdog.setText("" + (++hotdogCounter));
        }
        else if (e.getSource()==removeOneHotdog) {
            if (hotdogCounter>0)
                numberOfHotdog.setText("" + (--hotdogCounter));
        }
        if (e.getSource()==addOneGarlicbread) {
            numberOfGarlicbread.setText("" + (++garlicbreadCounter));
        }
        else if (e.getSource()==removeOneGarlicbread) {
            if(garlicbreadCounter>0)
                numberOfGarlicbread.setText("" + (--garlicbreadCounter));
        }
        if (e.getSource()==addPizza) {
            float pizzaPrice = (float) (pizzaCounter *14.99);
            pizzaOrder.setText("You ordered "+pizzaCounter + " Pizza(s) : " + pizzaPrice +"$");
            totalPrice +=pizzaPrice ;
            total.setText("Total :" + totalPrice);
        }
        if (e.getSource()==addShawarma) {
            float shawarmaPrice = (float) (shawarmaCounter*14.99) ;
            shawarmaOrder.setText("You ordered " + shawarmaCounter + " shawarma(s) : " + shawarmaPrice +"$" ) ;
            totalPrice += shawarmaPrice ;
            total.setText("Total :" + totalPrice);
        }
        if (e.getSource()==addBurger) {
            float burgerPrice = (float) (burgerCounter*5.99) ;
            burgerOrder.setText("You ordered " + burgerCounter + " burger(s) : " + burgerPrice +"$" ) ;
            totalPrice += burgerPrice ;
            total.setText("Total :" + totalPrice);
        }
        if (e.getSource()==addSpaghetti) {
            float spaghettiPrice = (float) (spaghettiCounter*7.99) ;
            spaghettiOrder.setText("You ordered " + spaghettiCounter + " spaghetti(s) : " + spaghettiPrice +"$" ) ;
            totalPrice += spaghettiPrice ;
            total.setText("Total :" + totalPrice);
        }
        if (e.getSource()==addHotdog) {
            float hotdogPrice = (float) (hotdogCounter*14.99) ;
            hotdogOrder.setText("You ordered " + hotdogCounter + " hotdog(s) : " + hotdogPrice +"$" ) ;
            totalPrice += hotdogPrice ;
            total.setText("Total :" + totalPrice);
        }
        if (e.getSource()==addGarlicbread) {
            float garlicbreadPrice = (float) (garlicbreadCounter*2.99) ;
            garlicbreadOrder.setText("You ordered " + garlicbreadCounter + " garlicbread(s) : " + garlicbreadPrice +"$" ) ;
            totalPrice += garlicbreadPrice ;
            total.setText("Total :" + totalPrice);
        }
        if (e.getSource()==done){
            saveAllOrders();
            TypeOfOrder typeOfOrder = new TypeOfOrder() ;
        }
        if (e.getSource()==newMeals) {
            NewMeals newMealsFrame = new NewMeals();
        }
    }
    public static void saveOrders ( String mealName , float price , int quantity) {
        if (quantity>0){

            String file = "src/Orders.csv" ;
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file , true))) {
                writer.write(user.getUserName() +","+ mealName +"," +price + quantity);
                writer.newLine();
            }
            catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }
    }
    private void saveAllOrders() {
        saveOrders("Pizza" , (float) 14.99, pizzaCounter) ;
        saveOrders("Shawarma" , (float) 14.99 , shawarmaCounter) ;
        saveOrders("Burger" ,(float) 5.99,burgerCounter ) ;
        saveOrders("Hotdog" , (float) 7.99,hotdogCounter) ;
        saveOrders("Spaghetti" , (float) 5.99, spaghettiCounter) ;
        saveOrders("Garlic Bread" , (float)2.99 , garlicbreadCounter);
        }

    private class MealButtonListener implements ActionListener {
        private String meal ;
        public MealButtonListener (String meal) {
            this.meal = meal ;
        }
        @Override
                public void actionPerformed(ActionEvent e) {
            String[] parts = meal.split(",") ;
            String mealName = parts[0] ;
            float price = Float.parseFloat(parts[1].replace("$" , " ")) ;
            Order order = new Order(mealName, price,currentQuantity) ;
            user.addOrder(order);
            saveOrders(user.getUserName() , price,currentQuantity);
        }
    }
}


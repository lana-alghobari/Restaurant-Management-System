package com.company;
import javax.swing.*;
import java.awt.* ;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import  java.io.* ;
// This class is done 18/1/2025
public class Login extends JFrame implements ActionListener {
   static JFrame login ;
   static JLabel label ;
   static JLabel logOrSign ;
   static JLabel name ;
   static JTextField nameField ;
   static JLabel password ;
   static JPasswordField passwordField ;
   static JButton signIn;
   static JButton done ;
   static JButton showPassword ;
    static JLabel loginError ;
    Login () {
        login = new JFrame("Welcome ");
        label = new JLabel("This is our modest Restaurant :)");
        logOrSign = new JLabel("Feel free to sign in or Log in if you already have an account :");
        name = new JLabel("Name :") ;
        nameField = new JTextField();
        password = new JLabel("Password :") ;
        passwordField = new JPasswordField();
        showPassword = new JButton("Show") ;
        showPassword.addActionListener(this);
        signIn = new JButton("Sign in");
        done = new JButton("Done");
        done.addActionListener(this);
        signIn.addActionListener(this);
        loginError = new JLabel() ;
        //--------- frame settings and adding ------------
        login.setSize(670 , 550);
        login.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        login.setVisible(true);
        login.setLayout(null);
        login.getContentPane().setBackground(new Color(131, 185, 182));

        //-------------Setting Bounds -------------
        label.setBounds(225 , 50 , 300 ,40);
        logOrSign.setBounds(150,70,350,50);
        name.setBounds(150,120,100,30);
        nameField.setBounds(150,150 , 300 , 40);
        password.setBounds(150 , 200 , 150 , 30);
        passwordField.setBounds(150 , 230 , 300 , 40);
        showPassword.setBounds(450 , 230 , 75 , 40);
        signIn.setBounds(150,300 , 150,50);
        done.setBounds(300 , 300 , 150 ,50);
        loginError.setBounds(150,260,300,40);

        //---------- Setting colors and fonts ---------------
        nameField.setBackground(new Color(192,192,192));
        passwordField.setBackground(new Color(192,192,192));
        showPassword.setBackground(new Color(146, 179, 209));
        signIn.setBackground(new Color(146, 179, 209));
        done.setBackground(new Color(146, 179, 209));

        showPassword.setBorder(BorderFactory.createEtchedBorder());
        signIn.setBorder(BorderFactory.createEtchedBorder());
        done.setBorder(BorderFactory.createEtchedBorder());

        showPassword.setFocusable(false);
        signIn.setFocusable(false);
        done.setFocusable(false);
        login.add(label) ;
        login.add(logOrSign) ;
        login.add(name) ;
        login.add(nameField) ;
        login.add(password) ;
        login.add(passwordField) ;
        login.add(showPassword) ;
        login.add(signIn) ;
        login.add(done) ;
        login.add(loginError) ;
        //----------end of frame -------------

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==showPassword) {
            passwordField.setEchoChar('\0');
        }
        if (e.getSource()==done) {
            UserRole userRole = new UserRole() ;
            String userName = nameField.getText() ;
            String Password = new String(passwordField.getPassword()) ;

            try {
                User user  = Authenticate(userName , Password) ;
                if (user!=null) {
                    login.dispose();
                    MainPage mainPage = new MainPage(user) ;
                }} catch( LoginException le)  {
            }
        }
        if(e.getSource()== signIn) {
            login.dispose();
            SignIn signIn  =new SignIn() ;
        }
    }
     static User Authenticate(String userName , String Password) throws com.company.LoginException {
        String file = "src/com/company/resUser.txt"  ;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] info = line.split("\t");
                if (info.length>1)
                if (info[0].equals(userName) && info[1].equals(Password)) {
                    User user = new User(userName) ;
                    OrderReader.loadOrdersForUser(user); ;
                    return user ;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        throw new com.company.LoginException("Username or password is incorrect", loginError);
    }
}

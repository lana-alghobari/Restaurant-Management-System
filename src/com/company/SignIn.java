package com.company;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
//done in 18/1/2025 2:57AM
public class SignIn extends JFrame implements ActionListener {
    static JFrame signIn ;
    static JLabel label ;
    static JLabel logOrSign ;
    static JLabel name ;
    static JTextField nameField ;
    static JLabel password ;
    static JPasswordField passwordField ;
    static JLabel rewrite ;
    static JPasswordField rewritePassword ;
    static JButton login ;
    static JButton done ;
    static JButton showPassword ;
    static JButton showPassword2 ;
    static JLabel error ;
    public SignIn () {
        //---------------frame---------------------
        signIn = new JFrame("Welcome ");
        label = new JLabel("This is our modest Restaurant :)");
        logOrSign = new JLabel("Feel free to sign in or Log in if you already have an account :");
        name = new JLabel("Name :") ;
        nameField = new JTextField();
        password = new JLabel("Password :") ;
        passwordField = new JPasswordField();
        showPassword = new JButton("Show") ;
        showPassword.addActionListener(this);
        rewrite =new JLabel("Rewrite password :") ;
        rewritePassword = new JPasswordField() ;
        showPassword2 = new JButton("Show") ;
        showPassword2.addActionListener(this);
        login= new JButton("login");
        done = new JButton("Done");
        login.addActionListener(this);
        done.addActionListener(this);
        error = new JLabel();

        //--------------Bounds------------------
        label.setBounds(225 , 50 , 300 ,40);
        logOrSign.setBounds(150,70,350,50);
        name.setBounds(150,120,100,30);
        nameField.setBounds(150,150 , 300 , 40);
        password.setBounds(150 , 200 , 150 , 30);
        passwordField.setBounds(150 , 230 , 300 , 40);
        showPassword.setBounds(450 , 230 , 75 , 40);
        rewrite.setBounds(150 , 280,300,30);
        rewritePassword.setBounds(150,310,300,40);
        showPassword2.setBounds(450 , 310,75, 40);
        login.setBounds(150,380 , 150,50);
        done.setBounds(300 , 380 , 150 ,50);
        error.setBounds(150,350,200,40);

        //----------------colors-------------
        nameField.setBackground(new Color(192,192,192));
        passwordField.setBackground(new Color(192,192,192));
        rewritePassword.setBackground(new Color(192,192,192));
        showPassword.setBackground(new Color(204,229,255));
        login.setBackground(new Color(204,229,255));
        done.setBackground(new Color(204,229,255));
        showPassword2.setBackground(new Color(204,229,255));


        //--------- frame settings and adding ------------
        signIn.setSize(670 , 550);
        signIn.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        signIn.setVisible(true);
        signIn.setLayout(null);
        signIn.getContentPane().setBackground(new Color(224,224,224));
        //--------------adding-----------------

        showPassword.setBorder(BorderFactory.createEtchedBorder());
        showPassword2.setBorder(BorderFactory.createEtchedBorder());
        login.setBorder(BorderFactory.createEtchedBorder());
        done.setBorder(BorderFactory.createEtchedBorder());

        showPassword.setFocusable(false);
        showPassword2.setFocusable(false);
        login.setFocusable(false);
        done.setFocusable(false);

        signIn.add(label) ;
        signIn.add(logOrSign) ;
        signIn.add(name) ;
        signIn.add(nameField) ;
        signIn.add(password) ;
        signIn.add(passwordField) ;
        signIn.add(showPassword) ;
        signIn.add(rewrite) ;
        signIn.add(rewritePassword) ;
        signIn.add(showPassword2) ;
        signIn.add(login) ;
        signIn.add(done) ;
        signIn.add(error);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==showPassword) {
            passwordField.setEchoChar('\0');
        }
        else if (e.getSource()==showPassword2) {
            rewritePassword.setEchoChar('\0');
        }
        if(e.getSource() == login) {
            signIn.dispose();
            Login login = new Login() ;
        }
        if (e.getSource()==done) {
            String username = nameField.getText() ;
            String Password = new String(passwordField.getPassword()) ;
            String pass2 = new String(rewritePassword.getPassword()) ;
            saveInfo(username , Password) ;
            User user = new User(username) ;
            if ((!password.equals(pass2))) {
                error.setText("Passwords doesn't match");
                error.setForeground(Color.RED);
            }
            signIn.dispose();
            MainPage mainPage = new MainPage(user) ;
        }
    }
    private static void saveInfo (String username , String Password) {
        String file = "src/com/company/resUser.txt"  ; ;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter( file , true))){
            writer.write(username + "\t" + Password);
            writer.newLine();
        }
        catch (IOException ioException) {
        }

    }
}

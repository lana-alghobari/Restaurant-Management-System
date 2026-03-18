package com.company;

import javax.swing.*;
import java.awt.*;

public class LoginException extends Exception{
    private JLabel error ;
    public LoginException (String msg , JLabel error) {
        super(msg);
        this.error = error ;
        setErrorMsg() ;
    }
    private void setErrorMsg() {
        if (error != null) {
            error.setForeground(Color.RED);
            error.setText(getMessage());
        }
    }
}

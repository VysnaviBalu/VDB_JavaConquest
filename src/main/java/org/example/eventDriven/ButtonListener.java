package org.example.eventDriven;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.TextField;

public class ButtonListener implements ActionListener {
    TextField emailInput;
    TextField passwordInput;
    TextField ageInput;

    ButtonListener(TextField emailInput, TextField passwordInput, TextField ageInput){
        this.emailInput = emailInput;
        this.passwordInput = passwordInput;
        this.ageInput = ageInput;
    }
    public void actionPerformed(ActionEvent e){
        System.out.println(emailInput.getText());
        System.out.println(passwordInput.getText());
        System.out.println(ageInput.getText());
    }
}

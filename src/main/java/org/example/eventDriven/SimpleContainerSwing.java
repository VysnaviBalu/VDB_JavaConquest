package org.example.eventDriven;

import javax.swing.*;
import java.awt.*;

public class SimpleContainerSwing extends JFrame {
    JLabel labelName, labelEmail, labelAge;
    JTextField textName, textEmail, textAge;

    JButton btnSubmit;

    SimpleContainerSwing(){
        labelName = new JLabel("Email :");
        labelName.setBounds(50,130,100,30);
        textName = new JTextField("Enter email");
        textName.setBounds(170,130,150,30);

        labelEmail = new JLabel("Password:");
        labelEmail.setBounds(50,170,100,30);
        textEmail = new JTextField("Enter password");
        textEmail.setBounds(170,170,150,30);

        labelAge = new JLabel("Age:");
        labelAge.setBounds(50,210,100,30);
        textAge = new JTextField("Enter Age");
        textAge.setBounds(170,210,150,30);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(165, 250, 100, 30);



        add(labelName);
        add(labelEmail);
        add(labelAge);
        add(textName);
        add(textEmail);
        add(textAge);
        add(btnSubmit);

        setLayout(null);
        setSize(400,400);
        setVisible(true);

    }

    public static void main(String[] args){
        new SimpleContainerSwing();
    }
}

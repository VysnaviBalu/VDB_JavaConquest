package org.example.eventDriven;

import java.awt.*;

public class SimpleContainer {
    SimpleContainer(){
        Frame frame = new Frame("Simple App");
        Label emailLabel = new Label("Email :");
        emailLabel.setBounds(50,130,100,30);
        TextField enterEmail = new TextField("Enter email");
        enterEmail.setBounds(170,130,150,30);
        Label passwordLabel = new Label("Password:");
        passwordLabel.setBounds(50,170,100,30);
        TextField enterPassword = new TextField("Enter password");
        enterPassword.setBounds(170,170,150,30);
        Label ageLabel = new Label("Age:");
        ageLabel.setBounds(50,210,100,30);
        TextField enterAge = new TextField("Enter Age");
        enterAge.setBounds(170,210,150,30);
        Button submitBtn = new Button("Submit");
        submitBtn.setBounds(165, 250, 100, 30);

        /*ActionListener submitListener = new ActionListener() {
            public void actionPerformed(ActionEvent e){
                System.out.println(enterEmail.getText());
                System.out.println(enterPassword.getText());
                System.out.println(enterAge.getText());
            }
        };
        submitBtn.addActionListener(submitListener);*/

        ButtonListener btnAction = new ButtonListener(enterEmail, enterPassword, enterAge);
        submitBtn.addActionListener(btnAction);

        frame.add(emailLabel);
        frame.add(passwordLabel);
        frame.add(ageLabel);
        frame.add(enterEmail);
        frame.add(enterPassword);
        frame.add(enterAge);
        frame.add(submitBtn);



        frame.setLayout(null);
        frame.setVisible(true);
        frame.setSize(500,500);
    }

    public static void main(String[] args){
        new SimpleContainer();
    }
}

package org.example.eventDriven;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Calculator extends Frame implements ActionListener{

    TextField displayNumbers;
    Button btn0,btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btnMultiply, btnPlus, btnDivide,btnMinus, btnEquals,btnC;
    Calculator(){

        displayNumbers = new TextField();
        displayNumbers.setBounds(20, 40, 250, 50);
        add(displayNumbers);
        displayNumbers.addActionListener(this);

        btn7 = new Button("7");
        btn7.setBounds(20,100,60,60);
        add(btn7);
        btn7.addActionListener(this);

        btn8 = new Button("8");
        btn8.setBounds(80,100,60,60);
        add(btn8);
        btn8.addActionListener(this);

        btn9 = new Button("9");
        btn9.setBounds(140,100,60,60);
        add(btn9);
        btn9.addActionListener(this);

        btnMultiply = new Button("*");
        btnMultiply.setBounds(200,100,60,60);
        add(btnMultiply);
        btnMultiply.addActionListener(this);

        btn4 = new Button("4");
        btn4.setBounds(20,160,60,60);
        add(btn4);
        btn4.addActionListener(this);

        btn5 = new Button("5");
        btn5.setBounds(80,160,60,60);
        add(btn5);
        btn5.addActionListener(this);

        btn6 = new Button("6");
        btn6.setBounds(140,160,60,60);
        add(btn6);
        btn6.addActionListener(this);

        btnMinus = new Button("-");
        btnMinus.setBounds(200,160,60,60);
        add(btnMinus);
        btnMinus.addActionListener(this);

        btn1 = new Button("1");
        btn1.setBounds(20,220,60,60);
        add(btn1);
        btn1.addActionListener(this);

        btn2 = new Button("2");
        btn2.setBounds(80,220,60,60);
        add(btn2);
        btn2.addActionListener(this);

        btn3 = new Button("3");
        btn3.setBounds(140,220,60,60);
        add(btn3);
        btn3.addActionListener(this);

        btnPlus = new Button("+");
        btnPlus.setBounds(200,220,60,60);
        add(btnPlus);
        btnPlus.addActionListener(this);

        btn0 = new Button("0");
        btn0.setBounds(20,280,60,60);
        add(btn0);
        btn0.addActionListener(this);

        btnEquals = new Button("=");
        btnEquals.setBounds(80,280,60,60);
        add(btnEquals);
        btnEquals.addActionListener(this);

        btnC = new Button("C");
        btnC.setBounds(140,280,60,60);
        add(btnC);
        btnC.addActionListener(this);

        btnDivide = new Button("/");
        btnDivide.setBounds(200,280,60,60);
        add(btnDivide);
        btnDivide.addActionListener(this);


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });


        setTitle("Calculator");
        setLayout(null);
        setVisible(true);
        setSize(300,400);
    }

    public void actionPerformed(ActionEvent e){
        String expression = displayNumbers.getText();

        if (e.getSource() == btn0){
           expression +="0";
           displayNumbers.setText(expression);
        } else if (e.getSource() == btn1){
            expression +="1";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn2){
            expression +="2";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn3){
            expression +="3";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn4){
            expression +="4";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn5){
            expression +="5";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn6){
            expression +="6";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn7){
            expression +="7";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn8){
            expression +="8";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btn9){
            expression +="9";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btnC){
            displayNumbers.setText("");
        } else if (e.getSource() == btnPlus){
            expression +="+";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btnMinus) {
            expression += "-";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btnMultiply) {
            expression += "*";
            displayNumbers.setText(expression);
        } else if (e.getSource() == btnDivide) {
            expression += "/";
            displayNumbers.setText(expression);
        }  else if (e.getSource() == btnEquals){
            String displayContent = displayNumbers.getText();
            int finalValue = 0;
            int[] values = Arrays.stream(displayContent.split("[+\\-*/]"))
                    .mapToInt(Integer::parseInt)
                    .toArray();
            List<Character> operation = new ArrayList<>();
            for(char c : displayContent.toCharArray()){
                if(c =='+' || c=='-'|| c=='*' || c=='/'){
                    operation.add(c);
                }
            }
            if(operation.get(0) == '+'){
                finalValue = values[0]+ values[1];
            } else if (operation.get(0)=='-'){
                finalValue = values[0]- values[1];
            } else if (operation.get(0)=='*'){
                finalValue = values[0] * values[1];
            } else if (operation.get(0)=='/'){
                finalValue = values[0] / values[1];
            }
            displayNumbers.setText(String.valueOf(finalValue));
        }
    }

    public static void main(String[] args){
        new Calculator();
    }
}

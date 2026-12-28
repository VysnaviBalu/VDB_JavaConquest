package org.example.eventDriven;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TallyCounter extends Frame {
    int count;
    TallyCounter(){

        Button btnCounter = new Button("Counter");
        btnCounter.setBounds(50, 100, 100, 30);
        Button btnReset = new Button("Reset");
        btnReset.setBounds(150,100, 100, 30 );
        TextField counterNumber = new TextField();
        counterNumber.setBounds(100, 150, 100, 30);
        Button btnClose = new Button();

        btnCounter.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                counterNumber.setText(String.valueOf(++count));
            }
        });
        btnReset.addActionListener (new ActionListener(){
            public void actionPerformed(ActionEvent e){
                count = 0;
                counterNumber.setText(String.valueOf(0));
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });


        add(btnCounter);
        add(btnReset);
        add(counterNumber);
        add(btnClose);

        setLayout(null);
        setTitle("Tally Counter");
        setVisible(true);
        setSize(400,400);
    }

    public static void main(String[] args){
        new TallyCounter();
    }
}

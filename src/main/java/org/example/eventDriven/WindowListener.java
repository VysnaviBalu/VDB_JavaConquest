package org.example.eventDriven;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class WindowListener extends Frame{

    WindowListener(){
        Button closeBtn = new Button();
        add(closeBtn);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setLayout(new FlowLayout());
        setSize(400,400);
        setVisible(true);
    }

    public static void main(String[] args){
        new WindowListener();
    }
}

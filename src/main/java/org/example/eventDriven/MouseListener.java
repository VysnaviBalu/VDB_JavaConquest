package org.example.eventDriven;

import javax.swing.event.MouseInputAdapter;
import javax.swing.event.MouseInputListener;
import java.awt.*;
import java.awt.event.*;

public class MouseListener extends Frame {
    Label status;

    Button btnClose;

    MouseListener(){
        status = new Label("This is Mouse!");
        status.setBounds(50,50,100,100);
        add(status);


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        addMouseListener(new MouseInputAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                status.setText("Mouse Clicked");
            }

            @Override
            public void mousePressed(MouseEvent e) {
                status.setText("Mouse Pressed");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                status.setText("Mouse Released");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                status.setText("Mouse Entered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                status.setText("Mouse Exited");
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                status.setText("Mouse Wheel Moved");
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                status.setText("Mouse Dragged");
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                status.setText("Mouse Moved");
            }
        });

        setTitle("Mouse Listener");
        setLayout(null);
        setSize(400,500);
        setVisible(true);

    }


    
    public static void main(String[] args){
        new MouseListener();
    }
}

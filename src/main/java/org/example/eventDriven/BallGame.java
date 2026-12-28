package org.example.eventDriven;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class BallGame extends Frame implements MouseMotionListener {
    int circleX = 200, circleY = 200, circleRadius = 20;
    BallGame(){
        addMouseMotionListener(this);
        setTitle("Ball Game");
        setLayout(null);
        setSize(500,500);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void paint(Graphics g){
        super.paint(g);
        g.setColor(Color.BLUE);
        g.fillOval(circleX, circleY,2*circleRadius, 2*circleRadius);
    }
    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int x = getX();
        int y = getY();

        if ( x < circleX + circleRadius){
            circleX++;
        } else if (x > circleX + circleRadius){
            circleX--;
        }

        if (y < circleY + circleRadius){
            circleY++;
        } else if (y > circleY + circleRadius){
            circleY--;
        }
        repaint();
    }

    public static void main(String[] args){
        new BallGame();
    }
}

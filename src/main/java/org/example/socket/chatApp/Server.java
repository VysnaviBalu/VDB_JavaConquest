package org.example.socket.chatApp;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.*;

public class Server extends Frame implements Runnable, ActionListener{

    TextField txtField;
    TextArea txtArea;
    Button btnSend;

    ServerSocket serverSocket;
    Socket socket;
    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;
    Thread chat;
    Server(){
        txtField = new TextField();
        txtField.setBounds(100,50,200,50);
        txtArea = new TextArea();
        txtArea.setBounds(100,150,200,100);
        btnSend = new Button("Send");
        btnSend.setBounds(100,300,100,50);

        btnSend.addActionListener(this);

        add(txtField);
        add(txtArea);
        add(btnSend);

        try{
            serverSocket = new ServerSocket(12000);
            socket = serverSocket.accept();
            dataInputStream = new DataInputStream(socket.getInputStream());
            dataOutputStream = new DataOutputStream(socket.getOutputStream());
        } catch (Exception e){

        }
        chat = new Thread(this);
        chat.setDaemon(true);
        chat.start();

        setLayout(null);
        setSize(400,400);
        setTitle("Server");
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String msg = txtField.getText();
        txtArea.append("Server says: "+msg+ "\n");
        txtField.setText("");
        try{
            dataOutputStream.writeUTF(msg);
            dataOutputStream.flush();
        } catch(Exception ex) {

        }


    }
    public void run(){
        while(true){
            try{
                String msg = dataInputStream.readUTF();
                txtArea.append("Client says: "+msg+ "\n");
            } catch (Exception e){

            }

        }
    }

    public static void main(String[] args){
        new Server();
    }
}

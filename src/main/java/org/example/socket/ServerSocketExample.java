package org.example.socket;

import java.io.IOException;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
public class ServerSocketExample {
    public static void main(String[] args) throws IOException{
        ServerSocket serverSocket = new ServerSocket(9999);
        Socket socket = serverSocket.accept();

        DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
        dataOutputStream.writeUTF("Hi Client!");
        dataOutputStream.flush();
        dataOutputStream.close();

    }
}

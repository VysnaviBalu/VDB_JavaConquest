package org.example.socket;

import java.io.IOException;
import java.io.DataInputStream;
import java.net.Socket;
public class SocketExample  {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost",9999);
        DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
        String msg = dataInputStream.readUTF();
        System.out.println("Server says: "+msg);
    }
}

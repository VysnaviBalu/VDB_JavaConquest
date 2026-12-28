package org.example.socket;

import java.net.DatagramSocket;
import java.net.SocketException;
import java.net.InetAddress;
import java.net.DatagramPacket;
public class DatagramServer {
    public static void main(String[] args) throws Exception{
        DatagramSocket datagramSocket = new DatagramSocket();
        String msg = "Hi Client!";

        InetAddress ip =  InetAddress.getByName("localhost");
        DatagramPacket datagramPacket =
                new DatagramPacket(msg.getBytes(), msg.length(), ip, 9999);

        datagramSocket.send(datagramPacket);
        datagramSocket.close();

    }
}

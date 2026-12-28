package org.example.socket;

import java.net.DatagramSocket;
import java.net.DatagramPacket;
public class DatagramClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket datagramSocket = new DatagramSocket();

        byte[] buffer = new byte[1024];

        DatagramPacket datagramPacket = new
                DatagramPacket(buffer, 1024);
        datagramSocket.receive(datagramPacket);

        String msg = new String(datagramPacket.getData());
        System.out.println(msg);

        datagramSocket.close();
    }
}

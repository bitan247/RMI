package UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPServer {
    public static void main(String[] args) throws Exception{
        DatagramSocket server = new DatagramSocket(6000);

       System.out.println("server started on port 6000");

        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(
                buffer,buffer.length
        );
        server.receive(packet);

        String message = new String(
                packet.getData(),0,packet.getLength()
                );
        System.out.println("client says "+ message);

        String reply = "hello client";
        byte[] replyData = reply.getBytes();
        InetAddress clientAddress = packet.getAddress();
        int clientPort= packet.getPort();
        DatagramPacket replyPacket = new DatagramPacket(
                replyData,
                replyData.length,
                clientAddress,
                clientPort
        );
        server.send(replyPacket);
        server.close();
    }
}


package UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClient {
    public static void main(String[] args) throws Exception{
        DatagramSocket client = new DatagramSocket();

        String message = "hello server";
        byte[] data = message.getBytes();
        InetAddress address = InetAddress.getByName("localhost");
        DatagramPacket packet = new DatagramPacket(
                data,
                data.length,
                address,
                6000
        );
        client.send(packet);

        byte[] buffer = new byte[1024];
        DatagramPacket response = new DatagramPacket(
                buffer,buffer.length
        );
        client.receive(response);
        String result = new String(
                response.getData(), 0,response.getLength()
        );
        System.out.println("server says:"+ result);
        client.close();
    }
}

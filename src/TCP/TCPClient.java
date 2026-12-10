package TCP;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TCPClient {
    public static void main (String [] args){
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("connected to server");
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream(),
                            StandardCharsets.UTF_8
                    ));
            PrintWriter output = new PrintWriter(
                    new OutputStreamWriter(
                            socket.getOutputStream(),
                            StandardCharsets.UTF_8
                    ), true
            );
            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in)
            );
            String message;
//keep communicating til user types bye
            while (true) {
                System.out.print("you:");
                message = keyboard.readLine();

                output.println(message);

                if (message.equalsIgnoreCase("bye")) {
                    break;
                }
                String reply = input.readLine();
                if (reply == null) {
                    System.out.println("server disconnected");
                    break;
                }
                System.out.println("server:" + reply);
            }
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package TCP;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TCPServer {
    public static void main(String[] args){
        try{
            ServerSocket server= new ServerSocket(5000);
            System.out.println("chat server started...");
            System.out.println("waiting for client...");

            Socket socket = server.accept();
            System.out.println("client connected");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );
            //input.readLine();
            PrintWriter output = new PrintWriter(
                    new OutputStreamWriter(
                            socket.getOutputStream(),
                            StandardCharsets.UTF_8
                    ) , true

            );
String message;
while((message= input.readLine())!=null){
    System.out.println("client:" + message);
    if (message.equalsIgnoreCase("bye")){
        output.println("bye");
        break;
    }
    output.println("echo:"+message);
}
socket.close();
server.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

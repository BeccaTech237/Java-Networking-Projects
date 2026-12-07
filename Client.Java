import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to Server!");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

        String serverMsg, clientMsg;
        while (true) {
            System.out.print("Client > ");
            clientMsg = keyboard.readLine();
            out.println(clientMsg);
            if (clientMsg.equalsIgnoreCase("bye")) break;

            serverMsg = in.readLine();
            if (serverMsg == null || serverMsg.equalsIgnoreCase("bye")) break;
            System.out.println("Server: " + serverMsg);
        }
        socket.close();
    }
}

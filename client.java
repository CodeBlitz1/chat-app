import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 1234)) {
            System.out.println("Connected to server!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            
            Thread readThread = new Thread(() -> {
                String msg;
                try {
                    while ((msg = input.readLine()) != null) {
                        System.out.println("Server: " + msg);

                        if (msg.equalsIgnoreCase("exit")) {
                            System.out.println("Server ended chat.");
                            break;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            
            Thread writeThread = new Thread(() -> {
                String msg;
                try {
                    while (true) {
                        msg = keyboard.readLine();
                        output.println(msg);

                        if (msg.equalsIgnoreCase("exit")) {
                            System.out.println("Chat ended.");
                            break;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            readThread.start();
            writeThread.start();

            
            readThread.join();
            writeThread.join();

            System.out.println("Disconnected.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
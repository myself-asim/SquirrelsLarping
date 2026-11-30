package server;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    public static void main(String[] args) {

        try (ServerSocket server = new ServerSocket(5000)) {

            System.out.println("Server started...");

            try (Socket client = server.accept()) {
                System.out.println("Client connected!");
            }

            System.out.println("Server closed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
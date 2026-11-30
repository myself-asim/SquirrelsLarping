package client;

import java.net.Socket;
public class ChatClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 5000);
            System.out.println("Connected To Server...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
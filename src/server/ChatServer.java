package server;

import database.DBConnection;
import datatypes.Queue;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import models.ChatMessage;

public class ChatServer {

    private static final int PORT = 5000;

    public static Queue<ClientHandler> connectionQueue = new Queue<ClientHandler>();

    public static Queue<ChatMessage> messageQueue = new Queue<ChatMessage>();

    public static void main(String[] args) {

        DBConnection.ensureDefaultRooms();

        Thread connectionWorker = new Thread(() -> {
            while (true) {
                ClientHandler client = connectionQueue.dequeue();

                if (client == null) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                } else {
                    ClientManager.addClient(client);
                    new Thread(client).start();
                }
            }
        });

        connectionWorker.start();

        Thread processorThread = new Thread(new MessageProcessor());
        processorThread.start();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Squirrels Larping Server Started!");
            System.out.println("Listening on port " + PORT);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New connection: " + socket.getInetAddress());

                ClientHandler client = new ClientHandler(socket);
                connectionQueue.enqueue(client);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

package server;

import database.DBConnection;
import datatypes.DoublyLinkedList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import models.ChatMessage;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;

    private int userId = -1;
    private String username = "Unknown";
    private int currentRoomId = -1;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            output = new PrintWriter(socket.getOutputStream(), true);

            String received;
            while ((received = input.readLine()) != null) {
                handleLine(received);
            }

        } catch (IOException e) {
            System.out.println("Client disconnected: " + username);
        } finally {
            cleanup();
        }
    }

    private void handleLine(String received) {
        String[] parts = received.split("\\|", 4);
        String command = parts[0];

        if ("AUTH".equals(command)) {
            handleAuth(parts);
            return;
        }

        if (userId == -1) {
            sendMessage("ERROR|Not authenticated");
            return;
        }

        if ("JOIN".equals(command)) {
            handleJoin(parts);
        } else if ("MSG".equals(command)) {
            handleChatMessage(parts);
        } else {
            sendMessage("ERROR|Unknown command");
        }
    }

    private void handleAuth(String[] parts) {
        if (parts.length < 3) {
            sendMessage("AUTH_FAIL|Invalid auth data");
            return;
        }

        try {
            int id = Integer.parseInt(parts[1]);
            String name = parts[2].trim();

            if (id <= 0 || name.isEmpty()) {
                sendMessage("AUTH_FAIL|Invalid user");
                return;
            }

            this.userId = id;
            this.username = name;
            sendMessage("AUTH_OK|" + userId + "|" + username);
            System.out.println("User connected: " + username + " (ID: " + userId + ")");

        } catch (NumberFormatException e) {
            sendMessage("AUTH_FAIL|Invalid user id");
        }
    }

    private void handleJoin(String[] parts) {
        if (parts.length < 2) {
            sendMessage("ERROR|Room ID missing");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[1]);

            if (roomId <= 0) {
                sendMessage("ERROR|Invalid room");
                return;
            }

            if (currentRoomId != -1) {
                ClientManager.leaveRoom(currentRoomId, this);
            }

            currentRoomId = roomId;
            ClientManager.joinRoom(roomId, this);
            sendMessage("JOIN_OK|" + roomId);

            DoublyLinkedList<ChatMessage> history = DBConnection.getMessagesForRoom(roomId);
            for (int i = 0; i < history.size(); i++) {
                ChatMessage msg = history.get(i);
                sendMessage("HISTORY|" + msg.getRoomId() + "|"
                        + safe(msg.getSenderName()) + "|"
                        + safe(msg.getContent()));
            }

        } catch (NumberFormatException e) {
            sendMessage("ERROR|Invalid room id");
        }
    }

    private void handleChatMessage(String[] parts) {
        if (parts.length < 3) {
            sendMessage("ERROR|Invalid message format");
            return;
        }

        try {
            int roomId = Integer.parseInt(parts[1]);
            String content = parts[2];

            if (content == null) {
                content = "";
            }
            content = content.trim();

            if (content.isEmpty() || content.length() > 1000) {
                sendMessage("ERROR|Message must be 1-1000 characters");
                return;
            }

            if (currentRoomId != roomId) {
                sendMessage("ERROR|Join the room first");
                return;
            }

            ChatMessage message = new ChatMessage(userId, username, roomId, content, "TEXT");
            ChatServer.messageQueue.enqueue(message);

        } catch (NumberFormatException e) {
            sendMessage("ERROR|Invalid room id");
        }
    }

    public void sendMessage(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public int getCurrentRoomId() {
        return currentRoomId;
    }

    private String safe(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", "/").replace("\n", " ").replace("\r", " ");
    }

    private void cleanup() {
        ClientManager.removeClient(this);
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Connection closed for: " + username);
    }
}

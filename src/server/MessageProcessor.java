package server;

import database.DBConnection;
import datatypes.LinkedList;
import models.ChatMessage;

public class MessageProcessor implements Runnable {

    @Override
    public void run() {
        while (true) {
            try {
                ChatMessage message = ChatServer.messageQueue.dequeue();

                if (message == null) {
                    Thread.sleep(50);
                    continue;
                }

                boolean saved = DBConnection.saveMessage(
                        message.getSenderId(),
                        message.getRoomId(),
                        message.getContent(),
                        message.getMessageType()
                );

                if (saved) {
                    System.out.println("Message saved: " + message.getContent());

                    String broadcast = "MSG|"
                            + message.getRoomId() + "|"
                            + safe(message.getSenderName()) + "|"
                            + safe(message.getContent());

                    synchronized (ClientManager.class) {
                        LinkedList<ClientHandler> clients = ClientManager.getClientsInRoom(message.getRoomId());
                        for (int i = 0; i < clients.size(); i++) {
                            ClientHandler client = clients.get(i);
                            if (client != null) {
                                client.sendMessage(broadcast);
                            }
                        }
                    }

                } else {
                    System.out.println("Message could not be saved.");
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                System.out.println("Error processing message: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private String safe(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", "/").replace("\n", " ").replace("\r", " ");
    }
}

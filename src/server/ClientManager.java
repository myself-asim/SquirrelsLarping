package server;

import datatypes.LinkedList;
import java.util.HashMap;
import java.util.Map;

public class ClientManager {

    private static LinkedList<ClientHandler> allClients = new LinkedList<ClientHandler>();

    private static Map<Integer, LinkedList<ClientHandler>> roomClients =
            new HashMap<Integer, LinkedList<ClientHandler>>();

    public static synchronized void addClient(ClientHandler client) {
        if (!allClients.contains(client)) {
            allClients.add(client);
        }
    }

    public static synchronized void removeClient(ClientHandler client) {
        allClients.remove(client);

        for (LinkedList<ClientHandler> clients : roomClients.values()) {
            clients.remove(client);
        }
    }

    public static synchronized void joinRoom(int roomId, ClientHandler client) {
        LinkedList<ClientHandler> clients = roomClients.get(roomId);
        if (clients == null) {
            clients = new LinkedList<ClientHandler>();
            roomClients.put(roomId, clients);
        }

        if (!clients.contains(client)) {
            clients.add(client);
        }
    }

    public static synchronized void leaveRoom(int roomId, ClientHandler client) {
        LinkedList<ClientHandler> clients = roomClients.get(roomId);
        if (clients != null) {
            clients.remove(client);
        }
    }

    public static synchronized LinkedList<ClientHandler> getClientsInRoom(int roomId) {
        LinkedList<ClientHandler> clients = roomClients.get(roomId);
        if (clients == null) {
            return new LinkedList<ClientHandler>();
        }
        return clients;
    }

    public static synchronized LinkedList<ClientHandler> getAllClients() {
        return allClients;
    }
}

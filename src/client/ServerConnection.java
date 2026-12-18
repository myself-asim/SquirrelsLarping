package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ServerConnection {

    public interface Listener {
        void onMessage(String line);
        void onDisconnected();
    }

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private Listener listener;
    private volatile boolean running = false;

    public void connect(String host, int port, Listener listener) throws IOException {
        this.listener = listener;
        this.socket = new Socket(host, port);
        this.input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.output = new PrintWriter(socket.getOutputStream(), true);
        this.running = true;

        Thread readerThread = new Thread(() -> listen());
        readerThread.setDaemon(true);
        readerThread.start();
    }

    private void listen() {
        try {
            String line;
            while (running && (line = input.readLine()) != null) {
                if (listener != null) {
                    listener.onMessage(line);
                }
            }
        } catch (IOException e) {
            // connection closed or lost
        } finally {
            running = false;
            if (listener != null) {
                listener.onDisconnected();
            }
        }
    }

    public void send(String line) {
        if (output != null) {
            output.println(line);
        }
    }

    public void close() {
        running = false;
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            // ignore close errors
        }
    }

    public boolean isConnected() {
        return running && socket != null && socket.isConnected() && !socket.isClosed();
    }
}

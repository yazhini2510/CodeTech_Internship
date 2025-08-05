import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static final int PORT = 12345;
    private static Set<ClientHandler> clientHandlers = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {
        System.out.println("Chat Server started on port " + PORT);
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                // Accept incoming client connection
                Socket socket = serverSocket.accept();
                System.out.println("New client connected: " + socket);
                
                // Create and start a new client handler thread
                ClientHandler clientHandler = new ClientHandler(socket);
                clientHandlers.add(clientHandler);
                clientHandler.start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    // Broadcast message to all clients
    public static void broadcast(String message, ClientHandler sender) {
        synchronized (clientHandlers) {
            for (ClientHandler ch : clientHandlers) {
                if (ch != sender) {
                    ch.sendMessage(message);
                }
            }
        }
    }

    // Remove disconnected client
    public static void removeClient(ClientHandler clientHandler) {
        clientHandlers.remove(clientHandler);
    }

    // Thread for each client
    static class ClientHandler extends Thread {
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);
                
                out.println("Welcome to the Chat! Type 'exit' to quit.");

                String message;
                while ((message = in.readLine()) != null) {
                    if (message.equalsIgnoreCase("exit")) {
                        break;
                    }
                    System.out.println( message);
                    Server.broadcast(message, this);
                }
            } catch (IOException e) {
                System.out.println("Error with client: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {}
                Server.removeClient(this);
                System.out.println("Client disconnected: " + socket);
            }
        }

        public void sendMessage(String message) {
            out.println(message);
        }
    }
}

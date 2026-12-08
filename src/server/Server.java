package server;

import java.io.*;
import java.net.*;
import java.util.List;
import java.util.concurrent.*;

public class Server {
    static void main(String[] args) {
        List<PrintWriter> clients = new CopyOnWriteArrayList<>(),
                modClients = new CopyOnWriteArrayList<>();
        ExecutorService pool = Executors.newFixedThreadPool(10);
        try (ServerSocket server = new ServerSocket(7000)) {
            System.out.println("server.Server is ready on port 7000");
            while (true) {
                Socket socket = server.accept();
                ClientHandler handler = new ClientHandler(socket, clients, modClients);
                pool.execute(handler);
            }
        } catch (IOException e) {System.out.println("server.Server error "+e);}
        finally {pool.shutdown();}
    }
}

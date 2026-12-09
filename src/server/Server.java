package server;

import java.io.*;
import java.net.*;
import java.util.List;
import java.util.concurrent.*;

public class Server {
    static void main(String[] args) {
        List<PrintWriter> clients = new CopyOnWriteArrayList<>(),
                modClients = new CopyOnWriteArrayList<>();
        ExecutorService pool = Executors.newFixedThreadPool(1000);
        try (ServerSocket server = new ServerSocket(7000)) {
            System.out.println(Texts.SERVER_IS_READY);
            while (true) {
                Socket socket = server.accept();
                ClientHandler handler = new ClientHandler(socket, clients, modClients);
                pool.execute(handler);
            }
        } catch (IOException e) {System.out.println(Texts.SERVER_ERROR.toString()+e);}
        finally {pool.shutdown();}
    }
}

package server;

import java.io.*;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.*;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final List<PrintWriter> clients,modClients;

    public ClientHandler(Socket socket, List<PrintWriter> clients, List<PrintWriter> modClients) {
        this.socket = socket;
        this.clients = clients;
        this.modClients = modClients;
    }

    @Override
    public void run() {

        PrintWriter out = null;
        String name = "";
        try (Socket client = socket){

            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            out = new PrintWriter(client.getOutputStream(), true);
            String message = in.readLine(),userMessage;

            if (message == null|| message.isBlank()) name = "Unknown";
            else name = message.trim();
            if (name.contains("MOD")) {modClients.add(out);}
            else clients.add(out);

            out.println(Texts.WELCOME.putInBetween("USER",name));
            if (name.contains("MOD")) out.println(Texts.MOD_ACTS);
            System.out.println(name+Texts.CONNECTED+(clients.size()+modClients.size()));

            ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
            while ((userMessage = in.readLine()) != null) {
                if (userMessage.equalsIgnoreCase("/quit")) break;
                String text = name+": "+userMessage;

                for (var modReceiver : modClients) {
                    synchronized (modReceiver) {
                        modReceiver.println(text);
                    }
                }

                int delayTimer =0;

                if (ModTools.spoilerControlMode(text)) delayTimer = 5;


                scheduler.schedule(()->{
                    String filteredText = ModTools.spoilerChecker(text);
                    for (var receiver : clients) {
                        synchronized (receiver) {
                            receiver.println(filteredText);
                        }
                    }ModTools.removeUsedAct(text);
                    }, delayTimer, TimeUnit.SECONDS);
            }
        } catch (IOException | InterruptedException e) {
            System.out.println(Texts.CLIENT_ERROR + e.getMessage());}
        finally {if (out != null) {clients.remove(out); modClients.remove(out);}
            System.out.println(name+Texts.HAS_LEFT+ (clients.size()+modClients.size()));
        }
    }
}
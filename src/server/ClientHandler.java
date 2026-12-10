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
        String name = "",message;
        try (Socket client = socket){

            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            out = new PrintWriter(client.getOutputStream(), true);
            name = in.readLine().trim();

            if (name.equals("MOD")|| name.isBlank()) name = "Anon #"+ModTools.addAnon();
            if (name.contains("MOD")) {modClients.add(out);}
            else clients.add(out);

            out.println(Texts.WELCOME.putInBetween("USER",name));
            if (name.contains("MOD")) out.println(Texts.MOD_GUIDE);
            System.out.println(name+Texts.CONNECTED+(clients.size()+modClients.size()));

            ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
            while ((message = in.readLine()) != null) {
                if (message.equalsIgnoreCase("/quit")) break;
                String text = name+": "+message;

                for (var modReceiver : modClients) {
                    synchronized (modReceiver) {
                        modReceiver.println(text);
                    }
                }

                ModTools.changeModes(text);
                scheduler.schedule(()->{
                    String handledText = ModTools.handleMessage(text);
                    for (var receiver : clients) {
                        synchronized (receiver) {
                            receiver.println(handledText);
                        }
                    }ModTools.removeUsedAct(text);
                    }, ModTools.delayUserStreamChat(text), ModTools.getTimeUnit());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println(Texts.CLIENT_ERROR + e.getMessage());}
        finally {if (out != null) {clients.remove(out); modClients.remove(out);}
            System.out.println(name+Texts.HAS_LEFT+ (clients.size()+modClients.size()));
        }
    }
}
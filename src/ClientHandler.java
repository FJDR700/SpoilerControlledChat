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

            out.println("Welcome "+name+" Write /quit to leave. \n[blank messages won't be sent]");
            if (name.contains("MOD")) out.println("[/sc = Spoiler Control Mode | /nc = Normal Chat Mode | /d = Delete Message]");
            System.out.println(name+" was connected. Online: "+(clients.size()+modClients.size()));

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
                if (ModTools.spoilerControlMode(text)) delayTimer = 10;

                scheduler.schedule(()->{
                    String filteredText = ModTools.spoilerChecker(text);
                    for (var receiver : clients) {
                        synchronized (receiver) {
                            receiver.println(filteredText);
                        }
                    }
                    }, delayTimer, TimeUnit.SECONDS);
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Client error: " + e.getMessage());}
        finally {if (out != null) {clients.remove(out); modClients.remove(out);}
            System.out.println(name+" has left: Online: "+ (clients.size()+modClients.size()));
        }
    }
}
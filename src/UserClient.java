import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class UserClient implements Runnable {
    private final BufferedReader in;
    public UserClient(BufferedReader in) {this.in = in;}

    @Override
    public void run() {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println(message);
            }
        } catch (IOException e) {System.out.println("Connection is closed.");}
    }

    public void chat() {
        try (Socket socket = new Socket("localhost", 7000)) {
            Scanner scan = new Scanner(System.in);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            System.out.print("[Blank names are not allowed]\n" +
                    "[Name with \"MOD\" to become moderator]\nWrite your name: ");
            String name = "";
            while(name.isBlank()) {name = scan.nextLine().trim();}
            out.println(name);

            Thread receiver = new Thread(new UserClient(in));
            receiver.setDaemon(true);
            receiver.start();

            while (scan.hasNextLine()) {
                String message = "";
                while (message.isBlank()){message = scan.nextLine().trim();}
                out.println(message);
                if (message.equalsIgnoreCase("/quit")) break;
            }
        } catch (IOException e) {
            System.out.println("Couldn't connect: "+e.getMessage());
        }
    }
}

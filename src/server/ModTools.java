package server;

import java.util.*;
import java.util.concurrent.TimeUnit;

public class ModTools {
    private static boolean spoilerControlled = true;
    private static List<Acts> acts = new ArrayList<>();
    private static long anonIndex = 1;
    private static int timer = 5;
    private static TimeUnit timeUnit = TimeUnit.SECONDS;

    public static long addAnon(){return anonIndex++;}

    public static void changeModes(String text) throws InterruptedException {
        String[] nameMessage = text.split(": ");
        if (nameMessage[0].contains("MOD")){
            switch (nameMessage[1].toLowerCase()) {
                case "/sc" -> {timer = 5; timeUnit = TimeUnit.SECONDS; spoilerControlled = true;}
                case "/n","/s0","/m0" -> spoilerControlled = false;
            }
        }
    }

    public static int delayUserStreamChat(String text) {
        String[] nameMessage = text.split(": ");
        if (nameMessage[0].contains("MOD") && nameMessage[1].matches("/[SsMm][1-9][0-9]*")){
            timer = Integer.parseInt(nameMessage[1].substring(2));
            switch (nameMessage[1].toLowerCase().substring(0,2)) {
                case "/s" -> timeUnit = TimeUnit.SECONDS;
                case "/m" -> timeUnit = TimeUnit.MINUTES;
            }
        }
        if (spoilerControlled && !nameMessage[0].contains("MOD")) return timer;
        else return 0;}

    public static TimeUnit getTimeUnit() {return timeUnit;}

    public static String handleMessage(String text){
        if (spoilerControlled){
            String[] nameMessage = text.split(": "),
                    instantActs = nameMessage[1].split("");
            if (nameMessage[0].contains("MOD") && instantActs[0].equals("/"))
                for (var c : instantActs){ switch (c.toLowerCase()){
                    case "d" -> acts.add(Acts.DELETE);
                    case "u" -> acts.add(Acts.UNTOUCH);
                    case "h" -> acts.add(Acts.HIGHLIGHT);
                    case "r" -> acts.clear();}}
            if (!nameMessage[0].contains("MOD") && !acts.isEmpty()){
            return switch (acts.getFirst()) {
                case DELETE ->  nameMessage[0]+": <message deleted>";
                case UNTOUCH ->  text;
                case HIGHLIGHT ->  nameMessage[0]+": ["+nameMessage[1]+"]";
            };}
        } return text;
    }

    public static void removeUsedAct(String text){
        if (!text.contains("MOD")&&!acts.isEmpty()) acts.removeFirst();}
}

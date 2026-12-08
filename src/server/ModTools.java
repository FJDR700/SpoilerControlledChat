package server;

import java.util.*;

public class ModTools {
    private static boolean spoilerControlled = true;
    private static List<Acts> acts = new ArrayList<>();

    public static boolean spoilerControlMode(String text) throws InterruptedException {
        String[] nameMessage = text.split(": ");
        if (nameMessage[0].contains("MOD")){
            switch (nameMessage[1].toLowerCase()) {
                case "/s" -> spoilerControlled = true;
                case "/n" -> spoilerControlled = false;
            }
        }
        if (spoilerControlled && !nameMessage[0].contains("MOD")) return true;
        else return false;
    }

    public static String spoilerChecker(String text){
        if (spoilerControlled){
            String[] nameMessage = text.split(": "),
                    instantActs = nameMessage[1].split("");
            if (nameMessage[0].contains("MOD"))
                for (var c : instantActs){if (instantActs[0].equals("/"))
                    switch (c.toLowerCase()){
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

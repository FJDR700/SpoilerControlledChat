public class ModTools {
    private static boolean noSpoilerMode = true, deleted = false;

    public static boolean spoilerSwitch(String name,String message){
        if (name.contains("MOD")){
            switch (message.toLowerCase()) {
                case "/nospoiler" -> noSpoilerMode = true;
                case "/normal" -> noSpoilerMode = false;
            }
        } return noSpoilerMode;
    }

    public static String spoilerFilter(String text){
        if (noSpoilerMode){
            String[] nameMessage = text.split(": ");
            if (nameMessage[0].contains("MOD") &&
                    nameMessage[1].equalsIgnoreCase("/delete")) deleted = true;
            if (!nameMessage[0].contains("MOD") && deleted){ deleted = false;
                return nameMessage[0]+": <message deleted>";}
        } return text;
    }
}

public class ModTools {
    private static boolean spoilerControlled = true, deletedMessage = false;

    public static boolean spoilerControlMode(String name, String message){
        if (name.contains("MOD")){
            switch (message.toLowerCase()) {
                case "/sc" -> spoilerControlled = true;
                case "/nc" -> spoilerControlled = false;
            }
        } return spoilerControlled;
    }

    public static String spoilerChecker(String text){
        if (spoilerControlled){
            String[] nameMessage = text.split(": ");
            if (nameMessage[0].contains("MOD") &&
                    nameMessage[1].equalsIgnoreCase("/d")) deletedMessage = true;
            if (!nameMessage[0].contains("MOD") && deletedMessage){ deletedMessage = false;
                return nameMessage[0]+": <message deleted>";}
        } return text;
    }
}

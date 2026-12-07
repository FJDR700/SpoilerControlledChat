public class ModTools {
    private static boolean spoilerControlled = true, deletedMessage = false;

    public static void spoilerControlMode(String text) throws InterruptedException {
        String[] nameMessage = text.split(": ");
        if (nameMessage[0].contains("MOD")){
            switch (nameMessage[1].toLowerCase()) {
                case "/sc" -> spoilerControlled = true;
                case "/nc" -> spoilerControlled = false;
            }
        } else if (spoilerControlled && !nameMessage[0].contains("MOD")) Thread.sleep(5000);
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

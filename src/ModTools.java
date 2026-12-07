public class ModTools {
    private static boolean spoilerControlled = true;
    private static int count = 0;

    public static boolean spoilerControlMode(String text) throws InterruptedException {
        String[] nameMessage = text.split(": ");
        if (nameMessage[0].contains("MOD")){
            switch (nameMessage[1].toLowerCase()) {
                case "/sc" -> spoilerControlled = true;
                case "/nc" -> spoilerControlled = false;
            }
        }
        if (spoilerControlled && !nameMessage[0].contains("MOD")) return true;
        else return false;
    }

    public static String spoilerChecker(String text){
        if (spoilerControlled){
            String[] nameMessage = text.split(": ");
            if (nameMessage[0].contains("MOD") &&
                    nameMessage[1].equalsIgnoreCase("/d")) count++;
            if (!nameMessage[0].contains("MOD") && count != 0){ count--;
                return nameMessage[0]+": <message deleted>";}
        } return text;
    }
}

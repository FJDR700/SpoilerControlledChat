package server;

public enum Texts {
    WELCOME("Welcome USER! Write /quit to leave."),
    MOD_ACTS("[/s = Spoiler control mode]\n" +
            "[/n = Normal chat mode]\n[/d = Delete message]\n" +
            "[/u = Untouch message]\n[/h = Highlight message]\n[/ra = Remove all inputted acts]"),
    CONNECTED(" was connected. Online: "),
    CLIENT_ERROR("Client error: "),
    HAS_LEFT(" has left: Online: "),
    SERVER_IS_READY("Server is ready on port 7000"),
    SERVER_ERROR("Server error ");


    private final String sweText;
    Texts(String sweText) {this.sweText = sweText;}

    @Override
    public String toString() {return sweText;}

    public String putInBetween(String regex,String text) {
        return sweText.replaceAll(regex, text);}
}

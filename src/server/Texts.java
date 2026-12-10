package server;

public enum Texts {
    WELCOME("Welcome USER to our stream chat! Write /quit to leave."),
    MOD_GUIDE("~~~~~~~~~~~~~~~~~~~~~STREAM CHAT MODES~~~~~~~~~~~~~~~~~~~~~~~\n" +
            "[/sc = Spoiler control mode] [/n, /s0 or /m0 = Normal mode]\n" +
            "\n~~~~~~~DELAY USER STREAM CHAT [Example: /s10 = 10 sec]~~~~~~~\n" +
            "[/s[n] = n sec] [/m[n] = n min] [Min-Max[n] = 1-999]\n" +
            "\n~~~HANDLE MESSAGES [Example: /hud...= 3+ handled messages]~~~\n" +
            "[/d = Delete message] [/u = Untouch message]\n" +
            "[/h = Highlight message] [/r = Remove all inputted acts]"),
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

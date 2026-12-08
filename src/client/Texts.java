package client;

public enum Texts {
    INPUT_NAME("[Name with \"MOD\" to become moderator]\nWrite your name: "),
    LOST_CONNECTION("Couldn't connect: "),
    CLOSED_CONNECTION("Connection is closed.");


    private final String sweText;
    Texts(String sweText) {this.sweText = sweText;}

    @Override
    public String toString() {return sweText;}

    public String putInBetween(String regex,String text) {
        return sweText.replaceAll(regex, text);}
}

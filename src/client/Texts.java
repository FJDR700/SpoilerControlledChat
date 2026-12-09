package client;

public enum Texts {
    INPUT_NAME("[Blank names or just \"MOD\" = Anon #n]\n[To become moderator: nameMOD / MODname]\nWrite your name: "),
    LOST_CONNECTION("Couldn't connect: "),
    CLOSED_CONNECTION("Connection is closed.");

    private final String sweText;
    Texts(String sweText) {this.sweText = sweText;}

    @Override
    public String toString() {return sweText;}
}

package backend.academy;

public interface Console {
    void print(Object obj);

    void println(Object obj);

    void printError(Object obj);

    void printHangman(int difficulty, int stage);

    String readStr();
}

package backend.academy;

import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class StandartConsole implements Console {
    private static final String RED_TEXT = "\u001B[31m";
    private static final String RESET = "\u001B[0m";
    private final PrintWriter outputStream;
    private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

    private final static String FULL = """
                 _______
                 |/    |
                 |    (_)
                 |    _|_
                 |   / | \\
                 |    / \\
                / \\""";

    private final static List<List<String>> HANGMAN = List.of(
        List.of(
            """
                 _
                 |
                 |
                 |
                 |
                 |
                / \\
                """,
            """
                 _______
                 |/    |
                 |
                 |
                 |
                 |
                / \\""",
            """
                 _______
                 |/    |
                 |    (_)
                 |    _|_
                 |
                 |
                / \\""",
            FULL
        ),
        List.of(
            """
                 _______
                 |/
                 |
                 |
                 |
                 |
                / \\""",

            """
                 _______
                 |/    |
                 |    (_)
                 |    _|_
                 |   /   \\
                 |
                / \\""",
            FULL),
        List.of(
            """
                 _______
                 |/    |
                 |    ( )
                 |    _|_
                 |
                 |
                / \\""",
            FULL)
    );

    public StandartConsole() {
        this.outputStream = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
    }

    @Override public void print(Object obj) {
        outputStream.write(obj.toString());
        outputStream.flush();
    }

    @Override public void println(Object obj) {
        outputStream.write(obj + "\n");
        outputStream.flush();
    }

    @Override
    public void printError(Object obj) {
        outputStream.write(RED_TEXT + obj + RESET + "\n");
        outputStream.flush();
    }

    @Override
    public void printHangman(int difficulty, int stage) {
        println(HANGMAN.get(difficulty).get(stage));
        outputStream.flush();
    }

    @Override public String readStr() {
        return scanner.nextLine().trim().toLowerCase();
    }
}

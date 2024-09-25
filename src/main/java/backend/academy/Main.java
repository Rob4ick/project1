package backend.academy;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        StandartConsole console = new StandartConsole();
        WordsHandler wordsHandler = new WordsHandler();
        Ask ask = new Ask();
        Hangman hangman = new Hangman(console, wordsHandler, ask);
        hangman.start();
    }
}

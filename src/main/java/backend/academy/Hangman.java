package backend.academy;

import lombok.Setter;
import java.util.Random;

@Setter
public class Hangman {
    private final StandartConsole console;
    private final WordsHandler wordsHandler;
    private Category category;
    private Level level;
    private Word word;
    private final Ask ask;

    public Hangman(StandartConsole console, WordsHandler wordsHandler, Ask ask) {
        this.console = console;
        this.wordsHandler = wordsHandler;
        this.ask = ask;
    }

    boolean check(char letter, StringBuilder userWord) {
        boolean answer = false;
        for (int i = 0; i < word.word().length(); i++) {
            if (word.word().charAt(i) == letter) {
                userWord.setCharAt(i, letter);
                answer = true;
            }
        }
        return answer;
    }

    private void run(Word word, int maxMistakes) {
        int mistakes = 0;
        StringBuilder userWord = new StringBuilder("_".repeat(word.word().length()));
        console.println(word.hint());
        console.println("You have "
            + maxMistakes
            + " attempts left. ");
        while (mistakes < maxMistakes && userWord.indexOf("_") != -1) {
            console.println("Your word:  " + userWord);
            char letter = ask.inputLetter(console);

            if (!check(letter, userWord)) {
                console.printHangman(level.ordinal(), mistakes);
                mistakes++;
                console.println("There is no such letter in the word. You have "
                    + (maxMistakes - mistakes)
                    + " attempts left.");
            }
        }
        console.println("Your word: " + userWord);
        if (mistakes == maxMistakes) {
            console.printError("You lose!!!");
        } else {
            console.println("You won!!!");
        }
    }

    public void start() {

        console.println("Welcome!");
        this.category = Category.valueOf(ask.input(Category.FOOD, console));
        this.level = Level.valueOf(ask.input(Level.EASY, console));
        try {
            this.word = wordsHandler.randomWord(category);
            Random random = wordsHandler.random();
        } catch (IllegalArgumentException e) {
            console.printError("There are no words of this category in the dictionary.");
            return;
        }
        run(word, level.maxMistakes);
    }
}

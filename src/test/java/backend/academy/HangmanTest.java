package backend.academy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class HangmanTest {
    @Mock
    private StandartConsole console;

    @Mock
    private WordsHandler wordsHandler;

    @Mock
    private Ask ask;

    @InjectMocks
    private Hangman hangman;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGameStartAndWin() {
        when(ask.input(Category.class, console)).thenReturn(Category.animals);
        when(ask.input(Level.class, console)).thenReturn(Level.easy);
        Word word = new Word("dog", Category.animals, "A common pet");
        when(wordsHandler.randomWord(Category.animals)).thenReturn(word);

        when(ask.inputLetter(console))
            .thenReturn('d')
            .thenReturn('o')
            .thenReturn('g');

        hangman.start();

        verify(console).println("Welcome!");
        verify(console).println("A common pet");
        verify(console, times(1)).println("You won!!!");
    }

    @Test
    void testGameStartAndLose() {
        when(ask.input(Category.class, console)).thenReturn(Category.food);
        when(ask.input(Level.class, console)).thenReturn(Level.easy);
        Word word = new Word("pie", Category.food, "A baked dish");
        when(wordsHandler.randomWord(Category.food)).thenReturn(word);

        when(ask.inputLetter(console))
            .thenReturn('x')
            .thenReturn('y')
            .thenReturn('z');

        hangman.start();

        verify(console).println("Welcome!");
        verify(console).println("A baked dish");  // Hint
        verify(console, times(1)).printError("You lose!!!");
    }

    @Test
    void testGameWithMixedGuesses() {
        when(ask.input(Category.class, console)).thenReturn(Category.music);
        when(ask.input(Level.class, console)).thenReturn(Level.easy);
        Word word = new Word("piano", Category.music, "A large instrument with keys");
        when(wordsHandler.randomWord(Category.music)).thenReturn(word);

        when(ask.inputLetter(console))
            .thenReturn('p')
            .thenReturn('x')
            .thenReturn('i')
            .thenReturn('y')
            .thenReturn('a')
            .thenReturn('n')
            .thenReturn('o');

        hangman.start();

        verify(console).println("Welcome!");
        verify(console).println("A large instrument with keys");
        verify(console, times(1)).println("You won!!!");
    }

    @Test
    void testCorrectLetterUpdate() {
        Word word = new Word("cat", Category.animals, "A common pet");
        StringBuilder userWord = new StringBuilder("___");
        hangman = new Hangman(console, wordsHandler, ask);
        hangman.word(word);
        boolean result = hangman.check('c', userWord);

        assertTrue(result);
        assertEquals("c__", userWord.toString());
    }

    @Test
    void testIncorrectLetterUpdate() {
        Word word = new Word("cat", Category.animals, "A common pet");
        StringBuilder userWord = new StringBuilder("___");
        hangman = new Hangman(console, wordsHandler, ask);

        hangman.word(word);
        boolean result = hangman.check('x', userWord);

        assertFalse(result);
        assertEquals("___", userWord.toString());
    }
}

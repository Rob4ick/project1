package backend.academy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.security.SecureRandom;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AskTest {
    private Console console;
    private SecureRandom randomSpy;
    private Ask ask;

    @BeforeEach
    public void setUp() {
        ask = new Ask();
        console = Mockito.mock(Console.class);
        randomSpy = spy(new SecureRandom());
        ask.random(randomSpy);
    }

    @Test
    public void testValidInput(){
        when(console.readStr()).thenReturn("a");
        char result = ask.inputLetter(console);
        assertEquals('a', result);
        verify(console).print("Enter the letter: ");
        verify(console, never()).printError(anyString());
    }

    @Test
    public void testInvalidInputAndRetry() {
        when(console.readStr()).thenReturn("1", "b");
        char result = ask.inputLetter(console);
        assertEquals('b', result);
        verify(console, times(2)).print("Enter the letter: ");
        verify(console).printError("Invalid letter!");
    }

    @Test
    public void testUpperCaseInput() {
        when(console.readStr()).thenReturn("C");
        char result = ask.inputLetter(console);
        assertEquals('c', result);
        verify(console).print("Enter the letter: ");
        verify(console, never()).printError(anyString());
    }

    @Test
    public void testValidEnumInput() {
        when(console.readStr()).thenReturn("food");
        Category result = Category.valueOf(ask.input(Category.FOOD, console));
        assertEquals(Category.FOOD, result);
        verify(console).print(contains("Select a category[ANIMALS, FOOD, MUSIC]: "));
        verify(console, never()).printError(anyString());
    }

    @Test
    public void testInvalidEnumInput() {
        when(console.readStr()).thenReturn("cars");
        when(randomSpy.nextInt(3)).thenReturn(2);
        Category result = Category.valueOf(ask.input(Category.FOOD, console));
        assertEquals(Category.MUSIC, result);
        verify(console).printError("Invalid Category");
        verify(console).print(contains("Your category is MUSIC"));
    }
}

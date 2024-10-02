package backend.academy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.security.SecureRandom;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class WordsHandlerTest {
    private WordsHandler wordsHandler;
    private SecureRandom randomMock;

    @BeforeEach
    void setUp() {
        randomMock = Mockito.mock(SecureRandom.class);
        wordsHandler = new WordsHandler();
        wordsHandler.random(randomMock);
    }

    @Test
    void testRandomWordFromAnimalCategory() {
        when(randomMock.nextInt(anyInt())).thenReturn(2);
        Word result = wordsHandler.randomWord(Category.ANIMALS);
        assertEquals(Category.ANIMALS, result.category());
        assertEquals("elephant", result.word());
        verify(randomMock).nextInt(5);
    }

    @Test
    void testRandomWordFromFoodCategory() {
        when(randomMock.nextInt(anyInt())).thenReturn(1);
        Word result = wordsHandler.randomWord(Category.FOOD);
        assertEquals(Category.FOOD, result.category());
        assertEquals("burger", result.word());
        verify(randomMock).nextInt(4);
    }
}

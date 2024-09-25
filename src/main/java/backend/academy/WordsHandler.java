package backend.academy;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.Setter;

public class WordsHandler {
    private final List<Word> dictionary = new ArrayList<>();
    @Setter private SecureRandom random = new SecureRandom();

    public WordsHandler() {
        dictionary.add(new Word("zebra", Category.animals, "The black and white horse"));
        dictionary.add(new Word("dolphin", Category.animals, "A highly intelligent sea creature"
            + " known for its playful behavior"));
        dictionary.add(new Word("elephant", Category.animals, "The largest land mammal with a trunk"));
        dictionary.add(new Word("kangaroo", Category.animals, "An Australian animal that hops and has a pouch"));
        dictionary.add(new Word("tiger", Category.animals, "A big cat with orange fur and black stripes"));
        dictionary.add(new Word("apple", Category.food, "A popular round fruit"));
        dictionary.add(new Word("burger", Category.food, "A sandwich made with a beef patty, often served with fries"));
        dictionary.add(new Word("sushi", Category.food, "A Japanese dish made with rice and raw fish"));
        dictionary.add(new Word("pizza", Category.food, "A popular Italian dish with cheese and tomato sauce"));
        dictionary.add(new Word("guitar", Category.music, "Musical instrument with 6 strings"));
        dictionary.add(new Word("violin", Category.music, "A small string instrument played with a bow"));
        dictionary.add(new Word("piano", Category.music, "A large instrument with keys, often found in"
            + " classical music"));
    }

    public Word randomWord(Category category) {
        int length = dictionary.stream()
            .filter(it -> Objects.equals(it.category(), category))
            .toArray().length;
        int index = random.nextInt(length);
        return dictionary.stream()
            .filter(it -> Objects.equals(it.category(), category)).toList().get(index);
    }
}

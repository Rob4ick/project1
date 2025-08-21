package backend.academy;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

public class WordsHandler {
    private final HashMap<Category, List<Word>> dictionary = new HashMap<>();
    @Getter @Setter private SecureRandom random = new SecureRandom();

    public WordsHandler() {

        for (int i = 0; i < Category.values().length; i++) {
            dictionary.put(Category.values()[i], new ArrayList<>());
        }

        dictionary.get(Category.ANIMALS).add(new Word("zebra", Category.ANIMALS, "The black and"
            + " white horse"));
        dictionary.get(Category.ANIMALS).add(new Word("dolphin", Category.ANIMALS, "A highly intelligent"
            + " sea creature known for its playful behavior"));
        dictionary.get(Category.ANIMALS).add(new Word("elephant", Category.ANIMALS, "The largest land"
            + " mammal with a trunk"));
        dictionary.get(Category.ANIMALS).add(new Word("kangaroo", Category.ANIMALS, "An Australian animal that hops and has a pouch"));
        dictionary.get(Category.ANIMALS).add(new Word("tiger", Category.ANIMALS, "A big cat with orange fur"
            + " and black stripes"));
        dictionary.get(Category.FOOD).add(new Word("apple", Category.FOOD, "A popular round fruit"));
        dictionary.get(Category.FOOD).add(new Word("burger", Category.FOOD, "A sandwich made with a beef"
            + " patty, often served with fries"));
        dictionary.get(Category.FOOD).add(new Word("sushi", Category.FOOD, "A Japanese dish made with rice"
            + " and raw fish"));
        dictionary.get(Category.FOOD).add(new Word("pizza", Category.FOOD, "A popular Italian dish with"
            + " cheese and tomato sauce"));
        dictionary.get(Category.MUSIC).add(new Word("guitar", Category.MUSIC, "Musical instrument with"
            + " 6 strings"));
        dictionary.get(Category.MUSIC).add(new Word("violin", Category.MUSIC, "A small string instrument"
            + " played with a bow"));
        dictionary.get(Category.MUSIC).add(new Word("piano", Category.MUSIC, "A large instrument with keys,"
            + " often found in classical music"));
    }

    public Word randomWord(Category category) {
        int index = random.nextInt(dictionary.get(category).size());
        return dictionary.get(category).get(index);
    }
}

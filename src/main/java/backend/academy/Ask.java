package backend.academy;

import java.security.SecureRandom;
import java.util.Arrays;
import lombok.Setter;

@Setter public class Ask {
    private SecureRandom random = new SecureRandom();

    public Ask() {}

    public char inputLetter(Console console) {
        String line;
        while (true) {
            console.print("Enter the letter: ");
            line = console.readStr().toLowerCase();
            if (line.length() == 1 && Character.isLetter(line.charAt(0))) {
                break;
            } else {
                console.printError("Invalid letter!");
            }
        }
        return line.charAt(0);
    }

    public <T extends Enum<T>> T input(Class<T> tClass, Console console) {
        T[] enums = tClass.getEnumConstants();
        console.print("Select a "
            + tClass.getSimpleName().toLowerCase()
            + Arrays.toString(enums) + ": ");
        String line = console.readStr();

        try {
            return Enum.valueOf(tClass, line);
        } catch (IllegalArgumentException e) {
            T obj = enums[random.nextInt(enums.length)];
            console.printError("Invalid "
                + tClass.getSimpleName().toLowerCase());
            console.print(tClass.getSimpleName()
                + " is randomly selected. Your "
                + tClass.getSimpleName().toLowerCase() + " is " + obj + "\n");
            return obj;
        }
    }
}

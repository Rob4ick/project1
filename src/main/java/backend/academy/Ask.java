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

    public String input(SelectableEnum selectableEnum, Console console) {
        SelectableEnum[] enums = selectableEnum.getValues();
        console.print("Select a "
            + selectableEnum.getName().toLowerCase()
            + Arrays.toString(enums) + ": ");
        String line = console.readStr();

        try {
            return selectableEnum.value(line);
        } catch (IllegalArgumentException e) {
            SelectableEnum obj = enums[random.nextInt(enums.length)];
            console.printError("Invalid "
                + selectableEnum.getName());
            console.print(selectableEnum.getName()
                + " is randomly selected. Your "
                + selectableEnum.getName().toLowerCase()
                + " is " + obj + "\n");
            return obj.toString();
        }
    }
}

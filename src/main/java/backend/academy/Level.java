package backend.academy;

public enum Level implements SelectableEnum {
    EASY(4),
    HARD(3),
    INSANE(2);
    public final int maxMistakes;

    Level(int maxMistakes) {
        this.maxMistakes = maxMistakes;
    }

    @Override
    public Level[] getValues() {
        return Level.values();
    }

    @Override
    public String value(String name) {
        return Level.valueOf(name.toUpperCase()).toString();
    }

    @Override
    public String getName() {
        return "Level";
    }
}

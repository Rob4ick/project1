package backend.academy;

public enum Level {
    easy(4),
    hard(3),
    insane(2);
    public final int maxMistakes;

    Level(int maxMistakes) {
        this.maxMistakes = maxMistakes;
    }
}

package backend.academy;

public interface SelectableEnum {
    String getName();

    SelectableEnum[] getValues();

    String value(String name);
}

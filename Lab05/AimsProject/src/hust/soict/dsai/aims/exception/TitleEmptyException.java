package hust.soict.dsai.aims.exception;

public class TitleEmptyException extends EmptyException {
    public TitleEmptyException() {
        super("Title cannot be empty");
    }
}

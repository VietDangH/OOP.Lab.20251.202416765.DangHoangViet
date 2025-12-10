package hust.soict.dsai.aims.exception;

public class CostEmptyException extends EmptyException {
    public CostEmptyException() {
        super("Cost cannot be empty");
    }
}

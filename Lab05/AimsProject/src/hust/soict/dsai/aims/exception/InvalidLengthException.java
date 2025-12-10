package hust.soict.dsai.aims.exception;

public class InvalidLengthException extends AIMSException {
    public InvalidLengthException(int length) {
        super("Invalid length: " + length);
    }
}

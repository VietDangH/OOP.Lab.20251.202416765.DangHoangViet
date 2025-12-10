package hust.soict.dsai.aims.exception;

public class NotFoundException extends AIMSException {
    public NotFoundException(String item) {
        super(item + " not found");
    }
}

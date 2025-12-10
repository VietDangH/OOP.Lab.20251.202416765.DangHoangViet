package hust.soict.dsai.aims.exception;

public class NegativePriceException extends AIMSException {
    public NegativePriceException(float price) {
        super("Price must be non-negative, got: " + price);
    }
}

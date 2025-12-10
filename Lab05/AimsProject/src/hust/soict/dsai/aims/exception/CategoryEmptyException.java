package hust.soict.dsai.aims.exception;

public class CategoryEmptyException extends EmptyException {
    public CategoryEmptyException() {
        super("Category cannot be empty");
    }
}

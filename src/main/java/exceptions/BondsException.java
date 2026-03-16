package exceptions;

public class BondsException extends RuntimeException {

    private final BondsError error;

    public BondsException(BondsError error) {
        super(error.getMessage());
        this.error = error;
    }

    public BondsError getError() {
        return error;
    }
}
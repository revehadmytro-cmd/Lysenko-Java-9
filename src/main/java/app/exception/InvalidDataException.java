package app.exception;

import java.util.List;

public class InvalidDataException extends RuntimeException {

    private final List<String> errors;

    public InvalidDataException(List<String> errors) {
        super(String.join("; ", errors));
        this.errors = errors;
    }

    public java.util.List<String> getErrors() {
        return errors;
    }
}

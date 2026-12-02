package modules.exceptions;

public class InvalidShipActionException extends RuntimeException {
    public InvalidShipActionException(String message) {
        super(message);
    }
}

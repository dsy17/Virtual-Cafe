package functions;

// thrown when a customer's order can't be understood, e.g. "order coffee" (no number)
public class InvalidOrderException extends Exception {
    public InvalidOrderException(String message) {
        super(message);
    }
}

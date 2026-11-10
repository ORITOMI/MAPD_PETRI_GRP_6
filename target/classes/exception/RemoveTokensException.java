package exception;
/*
 * An exception class that throws one when tokens can't be removed from a place
 */
public class RemoveTokensException extends RuntimeException {
    public RemoveTokensException(String message) {
        super(message);
    }
}

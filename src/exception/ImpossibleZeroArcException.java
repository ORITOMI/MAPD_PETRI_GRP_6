package exception;
/*
 * An exception class that throws one when a zero arc can't exist
 */
public class ImpossibleZeroArcException extends ImpossibleArcException {
    public ImpossibleZeroArcException(String message) {
        super(message);
    }
}

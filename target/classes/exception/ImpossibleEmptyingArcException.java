package exception;
/*
 * An exception class that throws one when an emptying arc can't exist
 */
public class ImpossibleEmptyingArcException extends ImpossibleArcException {
    public ImpossibleEmptyingArcException(String message) {
        super(message);
    }
}

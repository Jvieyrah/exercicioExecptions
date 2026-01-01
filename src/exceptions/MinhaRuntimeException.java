package exceptions;

public class MinhaRuntimeException extends RuntimeException {
    public MinhaRuntimeException() {
        super("Ocorreu um erro! (exceptions.MinhaRuntimeException)");
    }
}

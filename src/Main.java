import exceptions.MinhaException;
import exceptions.MinhaRuntimeException;


public class Main {
    public static void main(String[] args) {

        System.out.printf("Hello and welcome!");

        exemploTryCatchChecked();
       // exemploTryCatchFinally(); // <<--- comentado para permitir compilação.
        exemploTryCatchFinallyComException();

        metodoYRuntime(); // <<--- unchecked - compilador deixou executar sem exigir tratamento.
    }

    static void exemploTryCatchChecked() {
        try {
            metodoY();
        } catch (MinhaException e) {
            System.out.println("exemploTryCatchChecked Tratada no main: " + e.getMessage());
        }
    }

    static void exemploTryCatchFinally() {
        try {
            System.out.println("TRY - início exemploTryCatchFinally");
            int valor = 1 + 1;
            System.out.println("TRY - fim (valor=" + valor + ")");
        } catch (RuntimeException e) {
            System.out.println("CATCH - executou exemploTryCatchFinally: " + e.getMessage());
        } finally {
            System.out.println("FINALLY - executou exemploTryCatchFinally");
        }
    }

    static void exemploTryCatchFinallyComException() {
        try {
            System.out.println("TRY (com exception) - início exemploTryCatchFinallyComException");
            String texto = null;
            texto.length(); // chama metodo que lança NullPointerException
            System.out.println("TRY (com exception) - fim");
        } catch (RuntimeException e) {
            System.out.println("CATCH (com exception) - executou exemploTryCatchFinallyComException " + e.getMessage());
        } finally {
            System.out.println("FINALLY (com exception) - executou exemploTryCatchFinallyComException");
        }
    }

    static void metodoX() throws MinhaException {
        throw new MinhaException();
    }

    static void metodoY() throws MinhaException {
        metodoX();
    }

    static void metodoXRuntime() {
        throw new MinhaRuntimeException();
    }

    static void metodoYRuntime() {
        metodoXRuntime();
    }
}
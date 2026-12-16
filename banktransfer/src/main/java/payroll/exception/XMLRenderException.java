package payroll.exception;

public class XMLRenderException extends RuntimeException{
    public XMLRenderException(String message) {
        super(message);
    }
    public XMLRenderException(String message, Throwable cause) {
        super(message, cause);
    }
}

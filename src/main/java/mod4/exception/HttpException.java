package mod4.exception;

public class HttpException extends RuntimeException {

    private int status;

    public HttpException(String mensaje, int status) {
        super(mensaje);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}

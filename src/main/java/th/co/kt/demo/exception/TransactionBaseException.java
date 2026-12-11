package th.co.kt.demo.exception;

import org.springframework.http.HttpStatus;

public abstract class TransactionBaseException extends RuntimeException {
    private final HttpStatus status;
    private final String errorCode;

    public TransactionBaseException(HttpStatus status, String errorCode, String message) {
        super(message);
        this.status = status != null ? status : HttpStatus.INTERNAL_SERVER_ERROR;
        this.errorCode = errorCode;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

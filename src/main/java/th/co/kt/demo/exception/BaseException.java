package th.co.kt.demo.exception;

import org.springframework.http.HttpStatus;

public abstract class BaseException extends Exception {

    private HttpStatus status;
    private String errorCode;
    private String errMessage;

    public BaseException(HttpStatus status, String errorCode, String errMessage) {
        this.status = status;
        this.errorCode = errorCode;
        this.errMessage = errMessage;
    }

    public BaseException(String errorCode, String errMessage) {
        this.errorCode = errorCode;
        this.errMessage = errMessage;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrMessage() {
        return errMessage;
    }

    public void setErrMessage(String errMessage) {
        this.errMessage = errMessage;
    }
}


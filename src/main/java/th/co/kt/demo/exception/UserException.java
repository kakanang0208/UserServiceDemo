package th.co.kt.demo.exception;

import org.springframework.http.HttpStatus;

public class UserException extends BaseException {

    public UserException(HttpStatus status, String errorCode, String errMessage) {
        super(status, errorCode, errMessage);
    }

    public static UserException unauthorized(HttpStatus status, String errorCode, String errMessage) {
        return new UserException(status, errorCode, errMessage);
    }

    private UserException(String errorCode, String errMessage) {
        super(errorCode, errMessage);
    }

    public UserException badRequest(String errorCode, String errMessage) {
        return new UserException(errorCode, errMessage);
    }

    public static UserException noEmail() {
        return new UserException("BAD REQUEST","Email is required");
    }

    public static UserException noPassword() {
        return new UserException("BAD REQUEST","Password is required");
    }

    public static UserException emailExists() {
        return new UserException("BAD REQUEST", "Email is exists");
    }

    public static UserException loginFailed() {
        return new UserException("BAD REQUEST", "Login Failed");
    }
}

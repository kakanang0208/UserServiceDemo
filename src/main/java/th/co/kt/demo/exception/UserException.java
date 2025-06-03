package th.co.kt.demo.exception;

public class UserException extends BaseException {

    public UserException(String code) {
        super("user." + code);
    }

    public static UserException noEmail() {
        return new UserException("no.email");
    }

    public static UserException noPassword() {
        return new UserException("no.password");
    }

    public static UserException emailExists() {
        return new UserException("email.exists");
    }


    public static UserException loginFailed() {
        return new UserException("login.failed");
    }
}

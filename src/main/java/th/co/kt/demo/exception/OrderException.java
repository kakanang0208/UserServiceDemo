package th.co.kt.demo.exception;

public class OrderException extends BaseException {

    public OrderException(String code) {
        super("order." + code);
    }

    public static OrderException invalidUsername() {
        return new OrderException("invalid.username");
    }

    public static OrderException inactiveUsername() {
        return new OrderException("inactive.username");
    }
}

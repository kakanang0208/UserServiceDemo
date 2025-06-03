package th.co.kt.demo.exception;

public class PaymentException extends BaseException {

    public PaymentException(String code) {
        super("payment." + code);
    }
}


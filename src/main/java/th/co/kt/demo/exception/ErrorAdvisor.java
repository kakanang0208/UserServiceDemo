package th.co.kt.demo.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorAdvisor {

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ErrorResponse> handleBaseException(BaseException e) {
        ErrorResponse response = new ErrorResponse();
        response.setError(e.getErrorCode());
        response.setStatus(e.getStatus());
        response.setMessage(e.getErrMessage());
        return new ResponseEntity<>(response, e.getStatus());
    }

    public ResponseEntity<ErrorResponse> handleValidationException(BaseException e) {
        ErrorResponse response = new ErrorResponse(
                e.getStatus(),
                e.getErrorCode(),
                e.getMessage()
        );
        return ResponseEntity.status(e.getStatus()).body(response);
    }

    @ExceptionHandler(TransactionBaseException.class)
    public ResponseEntity<ErrorResponse> handleTransactionException(TransactionBaseException e) {
        ErrorResponse response = new ErrorResponse(
                e.getStatus(),
                e.getErrorCode(),
                e.getMessage()
        );
        return ResponseEntity.status(e.getStatus()).body(response);
    }
}

package th.co.kt.demo.exception;


import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponse {

    private LocalDateTime timeStamp = LocalDateTime.now();

    private HttpStatus status;

    private String error;

    private String message;

    public ErrorResponse() {
    }

    public ErrorResponse(HttpStatus status, String errorCode, String message) {
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

}

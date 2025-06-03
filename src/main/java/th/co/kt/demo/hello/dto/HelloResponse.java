package th.co.kt.demo.hello.dto;


public class HelloResponse {

    public String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HelloResponse(String message) {
        this.message = message;
    }


}

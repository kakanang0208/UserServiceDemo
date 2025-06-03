package th.co.kt.demo.hello;

import org.springframework.stereotype.Service;
import th.co.kt.demo.hello.dto.HelloResponse;

@Service
public class HelloService {

    public HelloResponse hello(){
        return new HelloResponse("Hello world");
    }
}

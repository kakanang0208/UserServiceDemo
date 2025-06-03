package th.co.kt.demo.hello;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import th.co.kt.demo.hello.dto.HelloResponse;

@RestController
@RequestMapping("/hello")
public class HelloClontroller {

    @Autowired
    private HelloService service;

    @GetMapping
    public HelloResponse hello(){
        return service.hello();
    }

    @GetMapping("/user")
    public String helloUser(@RequestParam(value = "name", required = false) String name){
        return "Hello "+name;
    }
}

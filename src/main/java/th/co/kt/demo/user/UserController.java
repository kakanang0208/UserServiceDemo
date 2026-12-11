package th.co.kt.demo.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import th.co.kt.demo.exception.UserException;
import th.co.kt.demo.user.dto.LoginRequest;
import th.co.kt.demo.user.dto.LoginResponse;
import th.co.kt.demo.user.dto.RegisterRequest;
import th.co.kt.demo.user.dto.RegisterResponse;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/auth/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) throws UserException {
        return service.register(request);
    }

    @PostMapping("/auth/login")
    public LoginResponse login(@RequestBody LoginRequest request) throws UserException {
        return service.login(request);
    }

}

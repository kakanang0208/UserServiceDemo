package th.co.kt.demo.user;

import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import th.co.kt.demo.exception.UserException;
import th.co.kt.demo.user.dto.LoginRequest;
import th.co.kt.demo.user.dto.LoginResponse;
import th.co.kt.demo.user.dto.RegisterRequest;
import th.co.kt.demo.user.dto.RegisterResponse;
import th.co.kt.demo.user.repository.User;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private  UserRepository repository;

    @Autowired
    private TokenService tokenService;

    public RegisterResponse register(RegisterRequest request) throws UserException {
        // validate request

        // validate email
        if (StringUtils.isEmpty(request.email())) {
            throw UserException.noEmail();
        }

        // TODO: validate email format

        // TODO: validate password strength
        User user = new User();
        user.setEmail(request.email());
        user.setPassword(request.password());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());

        user = repository.save(user);

        return new RegisterResponse(user.getId());
    }

    public boolean isEmailExists(String email) {
        return repository.existsByEmail(email);
    }

    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    public LoginResponse login(LoginRequest request) throws UserException {
        // validate request

        // validate email
        if (StringUtils.isEmpty(request.email())) {
            throw UserException.noEmail();
        }

        // validate password
        if (StringUtils.isEmpty(request.password())) {
            throw UserException.noPassword();
        }

//        Optional<User> opt = repository.findByEmail(request.email());
//        if (opt.isEmpty()) {
//            throw UserException.loginFailed();
//        }
//
//        User user = opt.get();
//        // TODO: use BCrypt to verify password
//        if (!user.getPassword().equals(request.password())) {
//            throw UserException.loginFailed();
//        }
        User user = new User();
        user.setId("001");
        user.setFirstName(request.email());

        String token = tokenService.tokenizer(user);

        return new LoginResponse(token);
    }


}

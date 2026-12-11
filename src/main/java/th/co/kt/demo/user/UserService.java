package th.co.kt.demo.user;

import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import th.co.kt.demo.exception.UserException;
import th.co.kt.demo.user.dto.LoginRequest;
import th.co.kt.demo.user.dto.LoginResponse;
import th.co.kt.demo.user.dto.RegisterRequest;
import th.co.kt.demo.user.dto.RegisterResponse;
import th.co.kt.demo.user.repository.User;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private  UserRepository repository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public RegisterResponse register(RegisterRequest request) throws UserException {

        if (StringUtils.isEmpty(request.email())) {
            throw UserException.noEmail();
        }

        if (isEmailExists(request.email())) {
            throw UserException.emailExists();
        }

        if (repository.existsByEmail(request.email())) {
            throw UserException.emailExists();
        }

        // TODO: validate email format

        // TODO: validate password strength
        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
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

        if (StringUtils.isEmpty(request.email())) {
            throw UserException.noEmail();
        }

        if (StringUtils.isEmpty(request.password())) {
            throw UserException.noPassword();
        }

        Optional<User> opt = repository.findByEmail(request.email());
        if (opt.isEmpty()) {
            throw UserException.loginFailed();
        }

        User user = opt.get();
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw UserException.loginFailed();
        }

        LocalDateTime expiresAt = jwtService.getExpirationDate();
        String token = jwtService.tokenizer(user, expiresAt);
        user.setTokenExpiresAt(expiresAt);
        repository.save(user);
        return new LoginResponse(token, user.getFirstName(),  user.getLastName());
    }


}

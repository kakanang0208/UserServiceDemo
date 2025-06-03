package th.co.kt.demo.user;

import org.springframework.data.repository.CrudRepository;
import th.co.kt.demo.user.repository.User;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, String> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndFirstName(String email, String firstName);

    Optional<User> findByEmail(String email);

}


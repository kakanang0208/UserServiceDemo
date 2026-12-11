package th.co.kt.demo.user;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import th.co.kt.demo.user.repository.User;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.Optional;
import java.util.TimeZone;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.issuer}")
    private String issuer;

    private static final ZoneId zoneId = ZoneId.of("Asia/Bangkok");

    public String tokenizer(User user, LocalDateTime expiresAt) {
        Date expire = Date.from(expiresAt.atZone(zoneId).toInstant());
        JWTCreator.Builder builder = JWT.create().withIssuer(issuer)
                .withSubject(user.getEmail())
                .withClaim("id", user.getId())
                .withExpiresAt(expire);

        if (StringUtils.isNotEmpty(user.getFirstName())) {
            builder.withClaim("name", user.getFirstName());
        }
        return builder.sign(algorithm());
    }

    public Optional<DecodedJWT> verify(String token) {
        try {
            JWTVerifier verifier = JWT.require(algorithm())
                    .withIssuer(issuer)
                    .build();

            return Optional.of(verifier.verify(token));
        } catch (JWTVerificationException exception) {
            return Optional.empty();
        }
    }

    private Algorithm algorithm(){
        return Algorithm.HMAC256(secret);
    }

    public LocalDateTime getExpirationDate() {
        return LocalDateTime.now(ZoneId.of("Asia/Bangkok")).plusHours(1);
    }
}

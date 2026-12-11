package th.co.kt.demo.config;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import th.co.kt.demo.exception.UserException;
import th.co.kt.demo.user.JwtService;
import th.co.kt.demo.user.UserRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Autowired
    @Qualifier("handlerExceptionResolver")
    private HandlerExceptionResolver resolver;

    public JwtAuthenticationFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Optional<String> token = Optional.ofNullable(request.getHeader("Authorization"));
        if (token.isPresent() && token.get().startsWith("Bearer ")) {
            String authToken = token.get();
            String auth = authToken.substring(7);
            Optional<DecodedJWT> decodedJWTOpt = jwtService.verify(auth);

            if (decodedJWTOpt.isEmpty()) {
                resolver.resolveException(request,
                        response,
                        null,
                        UserException.unauthorized(HttpStatus.UNAUTHORIZED, "401","Authentication fail"));
                return;
            }

            DecodedJWT decodedJWT = decodedJWTOpt.get();
            String userId = decodedJWT.getClaim("id").asString();
            String subject = Objects.requireNonNullElse(decodedJWT.getSubject(), "");
            boolean existEmail = userRepository.existsByEmail(subject);

            if (existEmail) {
                List<GrantedAuthority> authorities = new ArrayList<>();
                authorities.add(new SimpleGrantedAuthority("USER"));
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userId, "(protected)", authorities);

                SecurityContext context = SecurityContextHolder.getContext();
                context.setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }
}

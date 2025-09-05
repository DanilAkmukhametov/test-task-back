package test.task.testTask.services;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import test.task.testTask.DTO.AuthResponse;
import test.task.testTask.DTO.SignInRequest;
import test.task.testTask.DTO.SignUpRequest;
import test.task.testTask.models.Roles;
import test.task.testTask.Entity.User;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse singIn(SignInRequest request, HttpServletResponse response) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
        ));

        UserDetails userDetails = userService
                .userDetailsService()
                .loadUserByUsername(request.getUsername());

        String jwtToken = jwtService.generateToken(userDetails);
        setCookie(jwtToken, response);
        return new AuthResponse(jwtToken);
    }

    public AuthResponse singUp(SignUpRequest request, HttpServletResponse response) {
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Roles.ROLE_USER)
                .build();
        userService.create(user);
        String jwtToken = jwtService.generateToken(user);
        setCookie(jwtToken, response);
        return new AuthResponse(jwtToken);
    }

    //На фронте использование не реализовано
    @Deprecated
    private void setCookie(String token, HttpServletResponse response) {
        Cookie jwtCookie = new Cookie("jwt", token);
        jwtCookie.setHttpOnly(false);
        jwtCookie.setPath("/");
        response.addCookie(jwtCookie);
    }

}

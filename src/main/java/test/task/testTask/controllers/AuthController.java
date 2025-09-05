package test.task.testTask.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import test.task.testTask.DTO.AuthResponse;
import test.task.testTask.DTO.SignInRequest;
import test.task.testTask.DTO.SignUpRequest;
import test.task.testTask.services.AuthService;

import java.time.LocalDate;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Аутентификация")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Получение времени с сервера")
    @GetMapping("/time")
    public String getTime() {
        return LocalDate.now().toString();
    }

    @Operation(summary = "Регистрация пользователя")
    @PostMapping("/signup")
    public AuthResponse signUp(@RequestBody @Valid SignUpRequest request, HttpServletResponse response) {
        return authService.singUp(request, response);
    }

    @Operation(summary = "Авторизация пользователя")
    @PostMapping("/signin")
    public AuthResponse signIn(@RequestBody @Valid SignInRequest request, HttpServletResponse response) {
        return authService.singIn(request, response);
    }
}

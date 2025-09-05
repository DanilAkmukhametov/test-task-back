package test.task.testTask.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import test.task.testTask.DTO.SuccessResponse;
import test.task.testTask.services.UserService;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "API для авторизированных пользователей")
public class UserController {

    private final UserService service;

    @GetMapping("/admin")
    @Operation(summary = "Метод для пользователей ADMIN")
    @PreAuthorize(value = "hasAuthority('ROLE_ADMIN')")
    public String exampleAdmin() {
        return "Admin";
    }

    @GetMapping("/details")
    @Operation(summary = "Проверка своей роли")
    public String userDetails(Authentication authentication) {
        return "User: " + authentication.getName() + ", Roles: " + authentication.getAuthorities();
    }

    @GetMapping("/token")
    @Operation(summary = "Проверка валидности токена")
    public ResponseEntity<SuccessResponse> checkToken(Authentication authentication) {
        Object[] listRoles = authentication.getAuthorities().toArray();
        SuccessResponse successResponse = new SuccessResponse(authentication.getName(), listRoles[0].toString(), HttpStatus.OK.value(), System.currentTimeMillis());
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/setadmin")
    @Operation(summary = "Задать роль ADMIN для теста")
    public void setRoleAdmin() {
        service.setRoleAdmin();
    }

    @GetMapping("/setuser")
    @Operation(summary = "Задать роль USER для теста")
    public void setRoleUser() {
        service.setRoleUser();
    }
}

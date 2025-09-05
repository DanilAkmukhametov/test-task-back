package test.task.testTask.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import test.task.testTask.models.Roles;
import test.task.testTask.Entity.User;
import test.task.testTask.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User save(User user) {
        return userRepository.save(user);
    }

    public User create(User user) {
        if(userRepository.existByUsername(user.getUsername())) {
            throw new RuntimeException("Пользователь с таким именем уже существует, выполните вход");
        }
        return save(user);
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }

    public UserDetailsService userDetailsService() {
        return this::getByUsername;
    }


    public User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return getByUsername(username);
    }

    public void setRoleAdmin() {
        User user = getCurrentUser();
        user.setRole(Roles.ROLE_ADMIN);
        save(user);
    }

    public void setRoleUser() {
        User user = getCurrentUser();
        user.setRole(Roles.ROLE_USER);
        save(user);
    }
}

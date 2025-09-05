package test.task.testTask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import test.task.testTask.Entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query(nativeQuery = true, value = "select * from DanilTest where username = ?1")
    Optional<User> findByUsername(String username);
    @Query(nativeQuery = true, value = "select * from DanilTest where user_email = ?1")
    Optional<User> findByEmail(String email);

    default boolean existByUsername(String username) {
        return findByUsername(username).isPresent();
    };
}

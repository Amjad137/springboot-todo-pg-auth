package me.amjath.TodoExample.repository;

import me.amjath.TodoExample.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    //Spring will automatically understand that I should return user matching with the email : findBy<field>(filedType fieldName)
    Optional<User> findByEmail(String email);
}

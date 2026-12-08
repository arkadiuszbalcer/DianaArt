package pl.javastart.dianaart.user.repositories;
import org.springframework.data.repository.CrudRepository;
import pl.javastart.dianaart.user.entities.User;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
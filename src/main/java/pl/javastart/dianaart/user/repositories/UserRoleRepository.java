package pl.javastart.dianaart.user.repositories;
import org.springframework.data.repository.CrudRepository;
import pl.javastart.dianaart.user.entities.UserRole;

import java.util.Optional;

public interface UserRoleRepository extends CrudRepository<UserRole, Long> {
    Optional<UserRole> findByName(String name);
}
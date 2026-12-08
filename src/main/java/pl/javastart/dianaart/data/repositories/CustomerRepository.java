package pl.javastart.dianaart.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.javastart.dianaart.data.entities.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {
    CustomerEntity findByEmail(String email);
}

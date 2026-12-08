package pl.javastart.dianaart.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.javastart.dianaart.data.entities.VendorServiceEntity;

public interface ServiceRepositoryy extends JpaRepository<VendorServiceEntity, Long> {
    public VendorServiceEntity findByName(String name);
}

package pl.javastart.dianaart.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.javastart.dianaart.data.entities.VendorEntity;

public interface VendorRepository extends JpaRepository<VendorEntity, Long> {
    public VendorEntity findVendorEntityByName(String name);
}

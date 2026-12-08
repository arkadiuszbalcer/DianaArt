package pl.javastart.dianaart.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.javastart.dianaart.data.entities.ProductEntity;

public interface ProductRepositoryy extends JpaRepository<ProductEntity, Long> {

    ProductEntity  findByNameContainingIgnoreCase(String filterProducts);
}

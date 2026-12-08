package pl.javastart.dianaart.rating.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.javastart.dianaart.rating.entity.Rating;

import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    Optional<Rating> findByUser_EmailAndProduct_Id(String userEmail, Long productId);


    @Query("SELECT AVG(r.rating) FROM Rating r WHERE r.product.id = :productId")
    Integer findAverageRatingForProduct(@Param("productId") Long productId);

    Integer countByProductId(Long productId);
}

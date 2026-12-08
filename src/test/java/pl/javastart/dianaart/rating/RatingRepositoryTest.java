package pl.javastart.dianaart.rating;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.product.repository.ProductRepository;
import pl.javastart.dianaart.rating.dto.RatingDto;
import pl.javastart.dianaart.rating.dto.RatingDtoMapper;
import pl.javastart.dianaart.rating.repository.RatingRepository;
import pl.javastart.dianaart.rating.service.RatingService;
import pl.javastart.dianaart.user.entities.User;
import pl.javastart.dianaart.user.repositories.UserRepository;
import static org.junit.jupiter.api.Assertions.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@TestPropertySource(properties = {
        "spring.liquibase.enabled=false"})
@DataJpaTest
public class RatingRepositoryTest {
    @Autowired
    RatingRepository ratingRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    ProductRepository productRepository;
    RatingDtoMapper ratingDtoMapper = new RatingDtoMapper();

    private static final Logger log = LoggerFactory.getLogger(ProductRepository.class);

    @Test
    void rating_should_be_added_to_product() {

        //given
        Product product = new Product(null, "obraz", 25.00, "szalona wycieczka", "zwiedzanie", 5);
        productRepository.save(product);
        User user1 = User.builder()
                .email("ala@gmail.com")
                .password("dsfsd")
                .build();

        User user2 = User.builder()
                .email("adii@gmail.com")
                .password("dsfsd")
                .build();

        RatingDto ratingDto1 = RatingDto.builder()
                .productId(product.getId())
                .rating(3)
                .build();

        RatingDto ratingDto2 = RatingDto.builder()
                .productId(product.getId())
                .rating(5)
                .build();

        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.findByEmail("ala@gmail.com");
        userRepository.findByEmail("adii@gmail.com");
        RatingService ratingService = new RatingService(ratingRepository, userRepository, productRepository, ratingDtoMapper);

        //when
        ratingService.addOrUpdateRating("ala@gmail.com", ratingDto1);
        ratingService.addOrUpdateRating("adii@gmail.com", ratingDto2);
        ratingService.getRatingCountForProduct(product.getId());
        int averageRating = ratingService.getAverageRatingForProduct(product.getId());

        //then
        assertEquals(4, averageRating);
        log.info("user1email: {}", user1.getEmail());
        log.info("srednia ocena:{}", averageRating);
    }

    @Test
    void should_check_if_voting_user_is_register(){

        //given
        Product product = new Product(null, "obraz", 25.00, "szalona wycieczka", "zwiedzanie", 5);
        productRepository.save(product);

        User user1 = User.builder()
                .email("ala@gmail.com")
                .password("dsfsd")
                .build();


        RatingDto ratingDto1 = RatingDto.builder()
                .productId(product.getId())
                .rating(3)
                .build();

        //when
        userRepository.save(user1);
        RatingService ratingService = new RatingService(ratingRepository,userRepository,productRepository,ratingDtoMapper);


        //then
        RuntimeException runtimeException = assertThrows(RuntimeException.class,
                ()->ratingService.addOrUpdateRating("dfsdf",ratingDto1));
        assertEquals("User not found", runtimeException.getMessage());

            }
}

package pl.javastart.dianaart.rating.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.product.repository.ProductRepository;
import pl.javastart.dianaart.rating.dto.RatingDto;
import pl.javastart.dianaart.rating.dto.RatingDtoMapper;
import pl.javastart.dianaart.rating.entity.Rating;
import pl.javastart.dianaart.rating.repository.RatingRepository;
import pl.javastart.dianaart.user.entities.User;
import pl.javastart.dianaart.user.repositories.UserRepository;

@Service
@AllArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final RatingDtoMapper ratingDtoMapper;

    public RatingDto addOrUpdateRating(String userEmail, RatingDto ratingDto) {

        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepository.findById(ratingDto.productId()).orElseThrow(() -> new RuntimeException("Product not found"));
        Rating ratingToSaveOrUpdate = ratingRepository.findByUser_EmailAndProduct_Id(userEmail, ratingDto.productId())
                .map(rating -> {rating.setRating(ratingDto.rating());
                    return rating;
                })
                .orElseGet(()->ratingDtoMapper.mapRatingDtoToEntity(ratingDto,user,product));


        Rating savedRating= ratingRepository.save(ratingToSaveOrUpdate);
        Integer averageRating = getAverageRatingForProduct(product.getId());
        return ratingDtoMapper.mapRatingToDto(savedRating,averageRating);
    }

    public Integer getAverageRatingForProduct(long productId) {
        return ratingRepository.findAverageRatingForProduct(productId);

    }
    public  Integer getRatingCountForProduct(Long productId){
        return ratingRepository.countByProductId(productId);
    }
}


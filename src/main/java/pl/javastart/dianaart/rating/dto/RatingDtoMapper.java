package pl.javastart.dianaart.rating.dto;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.rating.entity.Rating;
import pl.javastart.dianaart.user.entities.User;
@Component
public class RatingDtoMapper {
    public RatingDto mapRatingToDto(Rating rating, Integer averageRating){
        return  RatingDto.builder()
                .productId(rating.getProduct().getId())
                .rating(rating.getRating())
                .averageRating(averageRating)
                .build();
    }
    public Rating mapRatingDtoToEntity(RatingDto ratingDto, User user, Product product) {
        return Rating.builder()
                .user(user)
                .product(product)
                .rating(ratingDto.rating())
                .build();
    }
}

package pl.javastart.dianaart.rating.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder

public record RatingDto(
        Long productId,
        int rating,
        Integer averageRating
) {
}

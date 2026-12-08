package pl.javastart.dianaart.product.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ProductDetailsDto {
    private final ProductDto productDto;
    private final int averageRating;
    private final int ratingCount;
}

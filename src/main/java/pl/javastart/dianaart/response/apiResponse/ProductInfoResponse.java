package pl.javastart.dianaart.response.apiResponse;

import pl.javastart.dianaart.product.dto.ProductDto;

public record ProductInfoResponse(
        boolean success,
        Integer averageRating,
        Integer ratingCount,
        ProductDto productDto,
        String error
) {
}

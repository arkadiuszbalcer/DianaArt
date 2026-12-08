package pl.javastart.dianaart.response.apiResponse;

public record RatingResponse(
        Boolean success,
        Long productId,
        Integer rating,
        Integer averageRating,
        String error
) {
}

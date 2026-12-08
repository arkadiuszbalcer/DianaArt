package pl.javastart.dianaart;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import pl.javastart.dianaart.response.apiResponse.RatingResponse;
import pl.javastart.dianaart.response.service.RatingResponseService;
import pl.javastart.dianaart.rating.service.RatingService;
import pl.javastart.dianaart.rating.dto.RatingDto;



@RestController
@AllArgsConstructor
@RequestMapping("/product/{productId}/rating")
public class RatingController {
    private final RatingService ratingService;
    private final RatingResponseService ratingResponseService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<RatingResponse> rateProduct(@RequestBody RatingDto ratingDto, Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ratingResponseService.ErrorResponse());
        }
        String userEmail = authentication.getName();
        RatingDto saved = ratingService.addOrUpdateRating(userEmail, ratingDto);
        return ResponseEntity.ok(ratingResponseService.SuccessResponse(
                saved.productId(),
                saved.rating(),
                saved.averageRating()
        ));
    }
}

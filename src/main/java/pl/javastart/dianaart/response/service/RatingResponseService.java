package pl.javastart.dianaart.response.service;

import org.springframework.stereotype.Service;
import pl.javastart.dianaart.response.apiResponse.RatingResponse;

@Service
public class RatingResponseService {
    public RatingResponse SuccessResponse(Long productId, Integer rating, Integer averageRating){
        return new RatingResponse(true,productId,rating,averageRating,"Ocena zapisana");
    }

    public RatingResponse ErrorResponse(){
        return new RatingResponse(false,null,null,null,"musisz być zalogowany, aby dodać ocenę");
    }
}

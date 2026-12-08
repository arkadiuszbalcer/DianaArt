package pl.javastart.dianaart.response.service;
import org.springframework.stereotype.Service;
import pl.javastart.dianaart.client.dto.CartItem;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.response.apiResponse.CartResponse;
import pl.javastart.dianaart.response.apiResponse.ProductInfoResponse;

@Service
public class ResponseService {
    public ProductInfoResponse createProductSuccessResponse(Integer averageRating, Integer ratingCount, ProductDto productDto) {

        return new ProductInfoResponse(true, averageRating, ratingCount, productDto,null);
    }

    public ProductInfoResponse createProductErrorResponse(String errorMessage) {
        return new ProductInfoResponse(false,  null, null, null, errorMessage);
    }



}
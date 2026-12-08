package pl.javastart.dianaart.product.service;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductDetailsDto;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.dto.ProductDtoMapper;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.rating.service.RatingService;

import java.util.Optional;

@AllArgsConstructor
@Service
public class ProductDetailsService {
    private final ProductService productService;
    private final ShoppingCartService shoppingCartService;
    private final RatingService ratingService;

    public ProductDetailsDto getProductDetails(Long productId){
        Product product= productService.findProductById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        int averageRating = Optional.ofNullable(ratingService.getAverageRatingForProduct(product.getId()))
                        .orElse(0);
        int ratingCount = Optional.ofNullable(ratingService.getRatingCountForProduct(product.getId())).orElse(0);
        ProductDto productDto = ProductDtoMapper.mapFromEntityToDto(product);
        return new  ProductDetailsDto(productDto,averageRating,ratingCount);

    }

}

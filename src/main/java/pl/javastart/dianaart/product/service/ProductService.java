package pl.javastart.dianaart.product.service;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductDetailsDto;
import pl.javastart.dianaart.product.dto.ProductPageResult;
import pl.javastart.dianaart.product.repository.ProductRepository;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.dto.ProductDtoMapper;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.rating.service.RatingService;

import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private  final RatingService ratingService;



    public ProductPageResult findAllProducts(int page) {
        int pageSize = 24;
        PageRequest pageRequest = PageRequest.of(page, pageSize, Sort.by("price").ascending());
        Page<Product> productPage = productRepository.findAll(pageRequest);

        List<ProductDetailsDto> productDetailsDto = productPage.getContent().stream().map(product -> {
                    int averageRating = Optional.ofNullable(ratingService.getAverageRatingForProduct(product.getId())).orElse(0);
                    int ratingCount = Optional.ofNullable(ratingService.getRatingCountForProduct(product.getId())).orElse(0);
                    ProductDto productDto = ProductDtoMapper.mapFromEntityToDto(product);

                    return new ProductDetailsDto(productDto,averageRating, ratingCount);
                })
                .collect(Collectors.toList());
        return new ProductPageResult(productDetailsDto, productPage.getTotalPages(), productPage.getNumber());
    }
    public Optional<Product> findProductById(long id) {
        return productRepository.findById(id);
    }

    public List<ProductDetailsDto> findProductsByCategory(String category) {
      return productRepository.findByCategory(category).stream()
              .map(product ->{
                      int averageRating = Optional.ofNullable(ratingService.getAverageRatingForProduct(product.getId())).orElse(0);
                      int ratingCount = Optional.ofNullable(ratingService.getRatingCountForProduct(product.getId())).orElse(0);
                      return new ProductDetailsDto(ProductDtoMapper.mapFromEntityToDto(product),averageRating,ratingCount);
              })
              .collect(Collectors.toList());
    }

    public List<ProductDto> searchProducts(String query) {
        List<Product> products = productRepository.searchByNameOrDetails(query);
        if (products.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No products found");
        }
        return products.stream().map(ProductDtoMapper::mapFromEntityToDto).toList();
    }
}
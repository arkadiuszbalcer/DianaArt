package pl.javastart.dianaart.product.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
@Getter
@AllArgsConstructor
public class ProductPageResult {
    private final List<ProductDetailsDto> products;
    private final int totalPages;
    private final int currentPage;

}
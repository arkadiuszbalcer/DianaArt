package pl.javastart.dianaart.product.dto;

import pl.javastart.dianaart.product.entity.Product;

import java.time.OffsetDateTime;

public class ProductDtoMapper {
    public static ProductDto mapFromEntityToDto(Product product){
        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .details(product.getDetails())
                .category(product.getCategory())
                .quantity(product.getQuantity())
                .build();
    }

    public static Product mapFromDtoToEntity(ProductDto productDto){
        return Product.builder()
                .id(productDto.id())
                .name(productDto.name())
                .price(productDto.price())
                .details(productDto.details())
                .category(productDto.category())
                .quantity(productDto.quantity())
                .build();
    }

}
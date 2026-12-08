package pl.javastart.dianaart.client.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import pl.javastart.dianaart.client.entity.ClientOrder;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.entity.Product;

import java.time.OffsetDateTime;

@Builder
@Getter
@Setter
public class OrderItemDto {
    private Long id;
    private ProductDto productDto;
    private Long clientOrderId;
    private Integer quantity;
    private OffsetDateTime orderDate;
}

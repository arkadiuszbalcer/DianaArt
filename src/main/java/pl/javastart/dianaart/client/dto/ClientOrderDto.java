package pl.javastart.dianaart.client.dto;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.entity.Product;

import java.time.OffsetDateTime;
import java.util.List;

@Builder
@Getter
@Setter
public class ClientOrderDto {

    private Long id;
    private OffsetDateTime orderDate;
    private List<ProductDto> products;
    private List<OrderItemDto> orderItems;


}

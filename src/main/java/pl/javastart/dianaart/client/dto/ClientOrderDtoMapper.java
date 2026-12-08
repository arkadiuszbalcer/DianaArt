package pl.javastart.dianaart.client.dto;
import pl.javastart.dianaart.client.entity.ClientOrder;
import pl.javastart.dianaart.product.dto.ProductDtoMapper;
import pl.javastart.dianaart.product.entity.Product;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ClientOrderDtoMapper {
    public static ClientOrderDto mapClientOrderToDTO(ClientOrder clientOrder){
        return ClientOrderDto.builder()
                .id(clientOrder.getId())
                .orderDate(clientOrder.getOrderDate())
                .products(clientOrder.getProductsFromOrderItems().stream()
                        .map(ProductDtoMapper::mapFromEntityToDto)
                        .toList()
                )
                .build();
    }

    public static ClientOrder mapClientOrderDtoToEntity(ClientOrderDto clientOrderDto){
        return ClientOrder.builder()
                .id(clientOrderDto.getId())
                .orderDate(clientOrderDto.getOrderDate())
                .build();
    }
}
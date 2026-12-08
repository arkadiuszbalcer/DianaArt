package pl.javastart.dianaart.client.dto;

import pl.javastart.dianaart.client.entity.ClientOrder;
import pl.javastart.dianaart.client.entity.OrderItem;
import pl.javastart.dianaart.product.dto.ProductDtoMapper;
import pl.javastart.dianaart.product.entity.Product;

public class OrderItemDtoMapper {
    public static OrderItemDto mapToDto(OrderItem item) {
        return OrderItemDto.builder()
                .id(item.getId())
                .productDto(ProductDtoMapper.mapFromEntityToDto(item.getProduct()))
                .clientOrderId(item.getClientOrder().getId())
                .quantity(item.getQuantity())
                .orderDate(item.getOrderDate())
                .build();
    }

    public static OrderItem mapToEntity(OrderItemDto dto, Product product, ClientOrder clientOrder) {
        return OrderItem.builder()
                .id(dto.getId())
                .product(ProductDtoMapper.mapFromDtoToEntity(dto.getProductDto()))
                .clientOrder(clientOrder)
                .quantity(dto.getQuantity())
                .orderDate(dto.getOrderDate())
                .build();

    }
}

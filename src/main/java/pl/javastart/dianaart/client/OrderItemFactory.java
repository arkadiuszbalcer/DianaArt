package pl.javastart.dianaart.client;

import pl.javastart.dianaart.client.entity.OrderItem;
import pl.javastart.dianaart.product.entity.Product;

import java.time.OffsetDateTime;

public class OrderItemFactory {
public static OrderItem createOrderItem(Product product, int quantity, OffsetDateTime orderDate){
        if(product == null){
            throw new IllegalArgumentException("Produkt nie może być null");
        }
        if(quantity <= 0){
            throw new IllegalArgumentException("Ilość musi być większa niż 0");
        }
        if(orderDate == null){
            orderDate = OffsetDateTime.now();
        }
        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setOrderDate(orderDate);
        return orderItem;
    }
}

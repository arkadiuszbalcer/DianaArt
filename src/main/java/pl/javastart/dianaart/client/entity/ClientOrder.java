package pl.javastart.dianaart.client.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import pl.javastart.dianaart.client.OrderItemFactory;
import pl.javastart.dianaart.product.entity.Product;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ClientOrder {
    private String userDetails;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "order_date")
    OffsetDateTime orderDate;
    @Builder.Default
    @OneToMany(mappedBy = "clientOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    public void  addProductToOrder(Product product, int quantity, OffsetDateTime time){

        if(product == null){
            throw new IllegalArgumentException("Produkt nie może być null");
        }
        if(quantity <= 0){
            throw new IllegalArgumentException("Ilość musi być większa niż 0");
        }OrderItem orderItem = findOrderItem(product);

        if(orderItem != null){
            orderItem.setQuantity(orderItem.getQuantity()+quantity);
        }
        else {
            orderItem = OrderItemFactory.createOrderItem(product, quantity, time);
            orderItems.add(orderItem);
        }
    }
    public void updateProductQuantity(Product product, int quantity, OffsetDateTime orderDate) {
        if (product == null) {
            throw new IllegalArgumentException("Produktu nie ma w zamówieniu");
        }
        if (quantity > 0) {
            OrderItem orderItem = findOrderItem(product);

            if (orderItem != null) {
                orderItem.setQuantity(quantity);

            } else {
                orderItem = OrderItemFactory.createOrderItem(product, quantity, orderDate);
                orderItems.add(orderItem);
            }
        } else {
            removeProduct(product);
        }
    }

    public void removeProduct(Product product) {
        if(product == null){
            throw new IllegalArgumentException("produktu nie ma w zamówieniu");
        }
        OrderItem orderItem = findOrderItem(product);
        if(orderItem == null){
            throw new IllegalArgumentException("produktu nie ma w zamówieniu");
        }
        orderItems.remove(orderItem);
    }


    public List<Product> getProductsFromOrderItems() {
        return orderItems.stream()
                .map(OrderItem::getProduct)
                .toList();
    }
    private OrderItem findOrderItem(Product product){
        return orderItems.stream()
                .filter(i->i.getProduct().equals(product))
                .findFirst()
                .orElse(null);
    }


    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserDetails() {
        return userDetails;
    }

    public void setUserDetails(String userDetails) {
        this.userDetails = userDetails;
    }


    public OffsetDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(OffsetDateTime orderDate) {
        this.orderDate = orderDate;
    }

}

package pl.javastart.dianaart.client.entity;

import jakarta.persistence.*;
import lombok.*;
import pl.javastart.dianaart.product.entity.Product;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Product product;
    @ManyToOne
    @JoinColumn(name = "client_order_id")
    private ClientOrder clientOrder;

    private Integer quantity;

    private OffsetDateTime orderDate;

}

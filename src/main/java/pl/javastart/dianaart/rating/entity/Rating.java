package pl.javastart.dianaart.rating.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.user.entities.User;
@Data
@Entity
@Table(name= "product_rating")
@Builder
@AllArgsConstructor
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    private Integer rating;

    public Rating() {
    }

}
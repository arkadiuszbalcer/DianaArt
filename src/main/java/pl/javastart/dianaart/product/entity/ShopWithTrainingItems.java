package pl.javastart.dianaart.product.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import pl.javastart.dianaart.product.dto.ProductForTrainning;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
public class ShopWithTrainingItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToMany(mappedBy = "shop")
    private List<ProductForTrainning> products = new ArrayList<>();
    public ShopWithTrainingItems(){}

}

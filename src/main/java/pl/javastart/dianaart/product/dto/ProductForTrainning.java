package pl.javastart.dianaart.product.dto;

import jakarta.persistence.*;
import pl.javastart.dianaart.product.entity.ShopWithTrainingItems;

@Entity
public class ProductForTrainning {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToOne
    private ShopWithTrainingItems shop;

    public ShopWithTrainingItems getShop() {
        return shop;
    }

    public void setShop(ShopWithTrainingItems shop) {
        this.shop = shop;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public  ProductForTrainning() {
    }
}

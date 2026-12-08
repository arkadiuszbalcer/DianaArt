package pl.javastart.dianaart.data.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@ToString
@Table(name = "Product")
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Product_id")
    private long productId;
    @Column(name = "Name")
    private String name;
    @Column(name = "Price")
    private BigDecimal price;
    @Column(name = "Vendor_id")
    private long vendorId;
}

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
@Table(name = "Services")
public class VendorServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Service_id")
    private long serviceId;
    @Column(name = "Name")
    private String name;
    @Column(name="Price")
    private BigDecimal price;
}

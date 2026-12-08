package pl.javastart.dianaart.client.dto;

import lombok.Getter;
import lombok.Setter;
import pl.javastart.dianaart.product.dto.ProductDto;

import java.util.Objects;

@Getter
@Setter
public class CartItem {
    private ProductDto productDto;
    Integer quantity;

    public CartItem(ProductDto productDto, Integer quantity) {
        this.productDto = productDto;
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartItem cartItem = (CartItem) o;
        return productDto != null &&
                cartItem.productDto != null &&
                Objects.equals(productDto.id(), cartItem.productDto.id());
    }

    @Override
    public int hashCode() {
        return productDto != null ? Objects.hash(productDto.id()) : 0;
    }
}

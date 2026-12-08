package pl.javastart.dianaart.response.apiResponse;

import pl.javastart.dianaart.client.dto.CartItem;
import pl.javastart.dianaart.product.dto.ProductDto;

public record CartResponse(
        boolean success,
        CartItem cartItem,
        Integer cartCount,
        Double totalOrderSum,
        String error
) {
}

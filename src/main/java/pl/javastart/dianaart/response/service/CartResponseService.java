package pl.javastart.dianaart.response.service;

import org.springframework.stereotype.Service;
import pl.javastart.dianaart.client.dto.CartItem;
import pl.javastart.dianaart.response.apiResponse.CartResponse;
@Service
public class CartResponseService {
    public CartResponse createCartSuccessResponse(CartItem cartItem, Integer cartCount,
                                                  Double totalOrderSum){
        return new CartResponse(true, cartItem,cartCount,totalOrderSum,null);
    }

    public CartResponse createCartErrorResponse(String errorMessage){
        return new CartResponse(false, null,null,null,errorMessage);
    }
}

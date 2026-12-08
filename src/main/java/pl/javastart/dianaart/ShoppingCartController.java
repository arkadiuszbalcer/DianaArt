package pl.javastart.dianaart;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.javastart.dianaart.client.dto.CartItem;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.response.apiResponse.CartResponse;
import pl.javastart.dianaart.response.apiResponse.ProductInfoResponse;

import java.util.HashMap;
import java.util.Map;

@Controller
@AllArgsConstructor
@RequestMapping("/shoppingCart")
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;


    @GetMapping
    public String getShoppingCart(Model model, HttpSession httpSession) {
        Map<String, Object> attributes = shoppingCartService.prepareCartAttributesForView(httpSession);
        model.addAllAttributes(attributes);
        return "shoppingCart"; // widok
    }

    @GetMapping("/debug")
    @ResponseBody
    public String showCartInSession(HttpSession httpSession) {
        Map<CartItem, Integer> shoppingCart = shoppingCartService.getShoppingCartFromSession(httpSession);
        return shoppingCart.toString(); // prosto wypisuje produkty i ilości
    }


    @PostMapping("/product")
    @ResponseBody
    public ResponseEntity<CartResponse> addProductToCart(@RequestBody ProductDto productDto, HttpSession httpSession) {
        return ResponseEntity.ok(
                shoppingCartService.addOrUpdateProduct(httpSession, productDto.id(), productDto.quantity(), productDto.orderDate()
                )
        );
    }

    @GetMapping("/count")
    @ResponseBody
    public ResponseEntity<CartResponse> getCartCount(HttpSession httpSession){
       return ResponseEntity.ok(shoppingCartService.getCartCount(httpSession));
    }


    @PatchMapping("/Quantity/{id}")
    @ResponseBody
    public ResponseEntity<CartResponse> updateProductQuantity(@RequestBody ProductDto productDto, @PathVariable("id") Long id, HttpSession httpSession) {
        return ResponseEntity.ok(shoppingCartService.addOrUpdateProduct(httpSession, id, productDto.quantity(), null));
    }
    @DeleteMapping("/product")
    @ResponseBody
    public ResponseEntity<CartResponse> removeProductFromCart(@RequestBody ProductDto productDto, HttpSession httpSession) {
        return ResponseEntity.ok(shoppingCartService.removeProduct(httpSession,productDto.id()));
    }

}
package pl.javastart.dianaart.client.services;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import pl.javastart.dianaart.client.dto.CartItem;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.dto.ProductDtoMapper;
import pl.javastart.dianaart.product.entity.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.javastart.dianaart.product.service.ProductService;
import pl.javastart.dianaart.response.apiResponse.CartResponse;
import pl.javastart.dianaart.response.service.CartResponseService;
import pl.javastart.dianaart.response.service.ResponseService;

import java.time.OffsetDateTime;
import java.util.*;

@Service
@Getter
@Setter
@AllArgsConstructor
public class ShoppingCartService {

    private static final Logger logger = LoggerFactory.getLogger(ShoppingCartService.class);
    private final ProductService productService;
    private final CartResponseService cartResponseService;
    private final UserDetailsService userDetailsService;
    private final String SESSION_CART_KEY = "shoppingCart";

    @SuppressWarnings("unchecked")
    public Map<CartItem, Integer> getShoppingCartFromSession(HttpSession httpSession){
      Map<CartItem, Integer> shoppingCart =  (Map<CartItem, Integer>) httpSession.getAttribute(SESSION_CART_KEY);
        if(shoppingCart==null ){
            shoppingCart = new HashMap<>();
        httpSession.setAttribute(SESSION_CART_KEY,shoppingCart);
    }
        return shoppingCart;
}
    public CartResponse removeProduct(HttpSession httpSession, Long productId) {
        Map<CartItem, Integer> shoppingCart = getShoppingCartFromSession(httpSession);
        logger.debug("Attempting to remove product with ID: {}", productId);
        CartItem cartItem= shoppingCart.keySet()
                .stream()
                .filter(product -> product.getProductDto().id().equals(productId))
                .findFirst()
                .orElse(null);

        // Jeśli produkt nie istnieje w koszyku, zwróć błąd
        if (cartItem == null) {
            return cartResponseService.createCartErrorResponse("Product not found in cart");
        }

        // Jeśli produkt istnieje, pobierz ilość, usuń produkt i policz sumy
        int quantity = shoppingCart.get(cartItem);
        shoppingCart.remove(cartItem);
        cartItem.setQuantity(0);


        int cartCount = shoppingCart.values().stream().mapToInt(Integer::intValue).sum();
        double totalOrderSum = getTotalOrderSum(httpSession);


        return cartResponseService.createCartSuccessResponse(cartItem, cartCount, totalOrderSum);
    }



    // Nowa metoda obsługująca dodawanie produktu i tworzenie odpowiedzi

    public CartResponse addOrUpdateProduct(HttpSession httpSession,Long productId, Integer quantity, OffsetDateTime orderDate) {
        Map<CartItem, Integer> shoppingCart = getShoppingCartFromSession(httpSession);
        Optional<Product> productOpt = productService.findProductById(productId);
        if (productOpt.isEmpty() || quantity == null) {
            return cartResponseService.createCartErrorResponse("Product not found or invalid quantity");
        }
        ProductDto productDto = ProductDtoMapper.mapFromEntityToDto(productOpt.get());
        CartItem cartItem = new CartItem(productDto,0);
        int currentQuantity = shoppingCart.getOrDefault(cartItem, 0);
        int newQuantity = currentQuantity + quantity;
        quantity = newQuantity;
        if (quantity <= 0) {
            cartItem.setQuantity(newQuantity);
            shoppingCart.remove(cartItem); // usuń produkt z koszyka
        } else {
            cartItem.setQuantity(newQuantity);
            shoppingCart.put(cartItem, newQuantity); // zaktualizuj ilość
        }

        int cartCount = shoppingCart.values().stream().mapToInt(Integer::intValue).sum();
        double totalOrderSum = getTotalOrderSum(httpSession);
        return cartResponseService.createCartSuccessResponse(cartItem, cartCount, totalOrderSum);
    }
    // Service
    public Map<String, Object> prepareCartAttributesForView(HttpSession httpSession) {
        Map<CartItem, Integer> shoppingCart = getShoppingCartFromSession(httpSession);
        double totalOrderSum = getTotalOrderSum(httpSession);
        int cartCount = getCartCount(httpSession).cartCount();

        Map<String, Object> attributes = new HashMap<>();
        if (shoppingCart.isEmpty()) {
            attributes.put("emptyCartMessage", "Koszyk jest pusty, dodaj produkty do koszyka.");
        } else {
            attributes.put("productQuantities", shoppingCart);
            attributes.put("totalOrderSum", totalOrderSum);
            attributes.put("cartCount", cartCount);
        }
        return attributes;
    }



    public double getTotalOrderSum(HttpSession httpSession) {
        Map<CartItem, Integer> shoppingCart = getShoppingCartFromSession(httpSession);
        return shoppingCart.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().getProductDto().price() * entry.getValue())
                .sum();
    }

    public void clearShoppingCart(HttpSession httpSession){
        Map<CartItem, Integer> shoppingCart = getShoppingCartFromSession(httpSession);
        shoppingCart.clear();
    }
    public CartResponse getCartCount(HttpSession httpSession){
        Map<CartItem, Integer> shoppingCart = getShoppingCartFromSession(httpSession);
        int cartCount = shoppingCart.values().stream().mapToInt(Integer::intValue).sum();
        return cartResponseService.createCartSuccessResponse(null,cartCount,null);
    }

}
package pl.javastart.dianaart;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductPageResult;
import pl.javastart.dianaart.product.service.ProductService;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.user.dto.UserRegistrationDto;

import java.util.List;


@AllArgsConstructor
@Controller
public class HomeShopController {
    private final ProductService productService;
    private final ShoppingCartService shoppingCartService;


    @GetMapping("/")
    public String home(Model model, @RequestParam(defaultValue = "0") int page, HttpSession httpSession) {
        ProductPageResult pageResult = productService.findAllProducts(page);
        int cartCount = shoppingCartService.getCartCount(httpSession).cartCount();


        model.addAttribute("products", pageResult.getProducts());
        model.addAttribute("currentPage", pageResult.getCurrentPage());
        model.addAttribute("totalPages", pageResult.getTotalPages());
        model.addAttribute("cartCount", cartCount);
        model.addAttribute("registrationForm", new UserRegistrationDto());


        return "homeShop";
    }
    @GetMapping("/search")
    public ResponseEntity<List<ProductDto>> searchProducts(@RequestParam String query) {
        List<ProductDto> products = productService.searchProducts(query);
        return ResponseEntity.ok(products);
    }
}
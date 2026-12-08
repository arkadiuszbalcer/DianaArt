package pl.javastart.dianaart;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductDetailsDto;
import pl.javastart.dianaart.product.service.ProductService;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.rating.service.RatingService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@AllArgsConstructor
@Controller
public class CategoryController {
    private final ProductService productService;
    private final ShoppingCartService shoppingCartService;


    @GetMapping("/category")
    public String getCategoryProducts(@RequestParam(defaultValue = "defaultCategory")String category,
                                      Model model, HttpSession httpSession) {
        List<ProductDetailsDto> products = productService.findProductsByCategory(category);
        int cartCount = shoppingCartService.getCartCount(httpSession).cartCount();

        model.addAttribute("products", products);
        model.addAttribute("category", category);
        model.addAttribute("cartCount", cartCount);

        return "category";
    }

    @GetMapping("/category-search")
    public String searchProductsByCategory(@RequestParam String category, @RequestParam String query, Model model) {
        List<ProductDto> products = productService.searchProducts(category);
        model.addAttribute("products", products);
        model.addAttribute("category", category);
        return "category";
    }
}
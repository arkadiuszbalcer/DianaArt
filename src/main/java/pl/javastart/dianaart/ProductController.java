package pl.javastart.dianaart;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import pl.javastart.dianaart.response.service.ResponseService;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductDetailsDto;
import pl.javastart.dianaart.product.service.ProductDetailsService;
import pl.javastart.dianaart.response.apiResponse.ProductInfoResponse;

@AllArgsConstructor
@Controller
public class ProductController {
    private final ProductDetailsService productDetailsService;
    private final ShoppingCartService shoppingCartService;
    private final ResponseService responseService;


    @PreAuthorize("isAuthenticated()")
    @GetMapping("/product/{productId}")
    public String getProduct(@PathVariable long productId,
                             Model model, HttpSession httpSession) {

        ProductDetailsDto details = productDetailsService.getProductDetails(productId);
        int cartCount = shoppingCartService.getCartCount(httpSession).cartCount();

        model.addAttribute("product", details.getProductDto());
        model.addAttribute("cartCount", cartCount);
        model.addAttribute("averageRating", details.getAverageRating());
        model.addAttribute("ratingCount", details.getRatingCount());
        return "product";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/product/{productId}/details")
    @ResponseBody
    public ResponseEntity<ProductInfoResponse> productDetails(@PathVariable Long productId) {
        ProductDetailsDto detailsDto = productDetailsService.getProductDetails(productId);
        ProductInfoResponse response = responseService.createProductSuccessResponse(
                detailsDto.getAverageRating(),
                detailsDto.getRatingCount(),
                detailsDto.getProductDto()
        );
        return ResponseEntity.ok(response);
    }
}

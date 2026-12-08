package pl.javastart.dianaart;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.javastart.dianaart.product.dto.ProductDetailsDto;
import pl.javastart.dianaart.product.service.ProductDetailsService;

import java.util.Map;

@RestController
@AllArgsConstructor
public class ProductDetailsController {
   private final ProductDetailsService productDetailsService;
   // @GetMapping("/")
   // public ResponseEntity<Map<String,Object>> getProductsDetails(Long productId) {
     //   ProductDetailsDto productDetailsDto = productDetailsService.getProductDetails(productId);
       // return null;
    //}
}

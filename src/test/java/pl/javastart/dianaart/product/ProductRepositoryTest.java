package pl.javastart.dianaart.product;

import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.access.method.P;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.TestPropertySource;
import pl.javastart.dianaart.client.dto.CartItem;
import pl.javastart.dianaart.client.services.ShoppingCartService;
import pl.javastart.dianaart.product.dto.ProductDto;
import pl.javastart.dianaart.product.dto.ProductDtoMapper;
import pl.javastart.dianaart.product.entity.Product;
import pl.javastart.dianaart.product.repository.ProductRepository;
import pl.javastart.dianaart.product.service.ProductService;
import pl.javastart.dianaart.response.apiResponse.CartResponse;
import pl.javastart.dianaart.response.service.CartResponseService;
import pl.javastart.dianaart.response.service.ResponseService;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@TestPropertySource(properties = {
        "spring.liquibase.enabled=false"})
@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;
    private ShoppingCartService shoppingCartService;
    @Mock
    private ProductService productService;
    @Mock
    private CartResponseService cartResponseService;
    @Mock
    private UserDetailsService userDetailsService;

    private static final Logger log = LoggerFactory.getLogger(ProductRepository.class);
    Map<CartItem, Integer> shoppingCart;

    List<Product> createProducts() {
        return List.of(

                new Product(1L, "książka", 10.00, "lnkjlnk", "relaks", 10),
                new Product(2L, "książka", 10.00, "lnkjlnk", "relaks", 10),
                new Product(3L, "książka", 10.00, "lnkjlnk", "relaks", 10)
        );
    }


    @BeforeEach
    void createShoppingCart() {
        shoppingCart = new HashMap<>();
    }

    @BeforeEach
    void setUp() {
        shoppingCartService = new ShoppingCartService(productService, cartResponseService, userDetailsService);
    }

    @Test
    void product_should_be_saved_in_database() {
        //given

        Product product = Product.builder()
                .name("książka")
                .price(10.00)
                .details("ll")
                .category("relaks")
                .quantity(1)
                .build();
        createShoppingCart();
        //when
        Product saved = productRepository.save(product);
        //then
        assertNotNull(saved.getId());

    }

    @Test
    void should_patch_product() {
        //given
        Product product = new Product(1L, "książka", 10.0, "lnkjlnk", "relaks", 50);

        //when
        when(productService.findProductById(1L)).thenReturn(Optional.of(product));
        when(cartResponseService.createCartSuccessResponse(any(), any(), any()))
                .thenAnswer(invocation -> {
                    CartItem item = invocation.getArgument(0);

                    Integer cartCount = invocation.getArgument(1);
                    Double totalOrderSum = invocation.getArgument(2);

                    return new CartResponse(true, item,cartCount, totalOrderSum, null);
                });
        HttpSession httpSession = new MockHttpSession();
        CartResponse response =  shoppingCartService.addOrUpdateProduct(httpSession, 1L, 5, null);

        //then
        assertEquals(5, response.cartCount());
        shoppingCart.forEach((cartItem, quantity) -> log.info("ShoppingCart Product: id={}, name={}, price={}, details={}, category={}, quantity={}",
                cartItem.getProductDto().id(), cartItem.getProductDto().name(), cartItem.getProductDto().price(), cartItem.getProductDto().details(), cartItem.getProductDto().category(), cartItem.getProductDto().quantity()));
    }

    @Test
    void product_should_be_added_to_shoppingCart() {
        //given
        Product product = new Product(1L, "książka", 10.0, "lnkjlnk", "relaks", 50);

       //when
        when(productService.findProductById(1L)).thenReturn(Optional.of(product));
        CartItem cartItem = new CartItem(ProductDtoMapper.mapFromEntityToDto(product), 1);

        // mock odpowiedzi z ResponseService
        when(cartResponseService.createCartSuccessResponse(any(), any(), any()))
                .thenAnswer(invocation -> {
                    CartItem item = invocation.getArgument(0);
                    Integer cartCount = invocation.getArgument(1);
                    Double totalOrderSum = invocation.getArgument(2);
                    return new CartResponse(true, item,cartCount, totalOrderSum, null);
                });
        HttpSession session = new MockHttpSession();

        CartResponse response = shoppingCartService.addOrUpdateProduct(session, 1L, 25, OffsetDateTime.now());

        //then
        assertNotNull(response);
        assertTrue(response.success());
        assertEquals(25, response.cartItem().getQuantity());
        assertEquals(25, response.cartCount());
        assertEquals(250.00, response.totalOrderSum());
        assertEquals("książka", response.cartItem().getProductDto().name());
        assertEquals(10.0, response.cartItem().getProductDto().price());
    }
    @Test
    void product_should_be_deleted_from_shopping_cart() {
        //given
        Product product = new Product(1L, "książka", 10.0, "lnkjlnk", "relaks", 50);

        //when
        when(shoppingCartService.getProductService().findProductById(1L)).thenReturn(Optional.of(product));
        when(cartResponseService.createCartSuccessResponse(any(), any(), any()))
                .thenAnswer(invocation -> {
                    CartItem item = invocation.getArgument(0);
                    Integer cartCount = invocation.getArgument(1);
                    Double totalOrderSum = invocation.getArgument(2);
                    return new CartResponse(true, item, cartCount, totalOrderSum, null);
                });

        HttpSession httpSession1 = new MockHttpSession();
        CartResponse response = shoppingCartService.addOrUpdateProduct(httpSession1, 1L, 50, null);
        CartResponse response1 = shoppingCartService.removeProduct(httpSession1,1L);

        //then
        assertNotNull( response1.cartItem().getQuantity());
        log.info("cartItem quantity:{}", response1.cartItem().getQuantity());
    }

}
package pl.javastart.dianaart.client.services;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pl.javastart.dianaart.client.entity.ClientOrder;
import pl.javastart.dianaart.client.reposiotiries.ClientOrderRepository;
import pl.javastart.dianaart.config.security.CustomUserDetailsService;
import pl.javastart.dianaart.product.entity.Product;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class ClientOrderService {
    private final ClientOrderRepository clientOrderRepository;
    private final ShoppingCartService shoppingCartService;
    private final CustomUserDetailsService userDetailsService;
    private static final Logger logger = LoggerFactory.getLogger(ShoppingCartService.class);

    public ClientOrderService(ClientOrderRepository clientOrderRepository, ShoppingCartService shoppingCartService, CustomUserDetailsService userDetailsService) {
        this.clientOrderRepository = clientOrderRepository;
        this.shoppingCartService = shoppingCartService;
        this.userDetailsService = userDetailsService;
    }

   /* public void addProduct(Product product, int quantity, OffsetDateTime orderDate) {
       ClientOrder clientOrder = clientOrderRepository.findAll(product);

        if (clientOrder == null) {
            clientOrder = new ClientOrder();
            shoppingCartService.setClientOrder(clientOrder);

        }
        if (clientOrder.getOrderDate() == null) {
            clientOrder.setOrderDate(orderDate != null ? orderDate : OffsetDateTime.now());
            logger.info("Order date set to: {}", clientOrder.getOrderDate());
        }
        String userEmail = userDetailsService.getCurrentUserEmail(); // Wywołanie wcześniej zdefiniowanej metody
        if (userEmail != null && clientOrder.getUserDetails() == null) {
            clientOrder.setUserDetails(userEmail);
            logger.info("User details set to: {}", userEmail);
        }

        clientOrder.addProductToOrder(product, quantity, orderDate);
        clientOrderRepository.save(clientOrder);
    }

    */
    public ClientOrder createOrderFromCart(Map<Product, Integer> cart, OffsetDateTime orderDate) {
        if (cart.isEmpty()) throw new IllegalStateException("Cart is empty");

        ClientOrder order = new ClientOrder();
        order.setOrderDate(orderDate != null ? orderDate : OffsetDateTime.now());

        String userEmail = userDetailsService.getCurrentUserEmail();
        if (userEmail != null) {
            order.setUserDetails(userEmail);
        }

        cart.forEach((product, quantity) -> order.addProductToOrder(product, quantity, orderDate));
        return clientOrderRepository.save(order);
    }

    public Map<String, Object> removeProductFromOrder(Long orderId, Long productId, HttpSession httpSession) {
        Map<String, Object> response = new HashMap<>();
        Optional<ClientOrder> optionalClientOrder = clientOrderRepository.findById(orderId);

        if (optionalClientOrder.isEmpty()) {
            response.put("success", false);
            response.put("error", "Order not found");
            return response;
        }
        ClientOrder clientOrder = optionalClientOrder.get();

        // Znajdź i usuń produkt z zamówienia
        boolean removed = clientOrder.getProductsFromOrderItems().removeIf(product -> product.getId().equals(productId));

        if (removed) {
            // Usuń produkt również z koszyka
            shoppingCartService.removeProduct(httpSession, productId);

            if (clientOrder.getProductsFromOrderItems().isEmpty()) {
                // Jeśli zamówienie jest teraz puste, usuń je z bazy danych
                clientOrderRepository.delete(clientOrder);
            } else {
                // W przeciwnym razie, zapisz zaktualizowane zamówienie
                clientOrderRepository.save(clientOrder);
            }

            response.put("success", true);
            response.put("cartCount", clientOrder.getProductsFromOrderItems().size());  // Zaktualizuj z liczbą produktów w koszyku
        } else {
            response.put("success", false);
            response.put("error", "Product not found in the order");
        }
        return response;

    }
    @Transactional
    public ClientOrder finalizeOrder(Map<Product, Integer> cart, String userEmail, HttpSession httpSession) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalStateException("Cannot finalize empty cart");
        }

        ClientOrder order = new ClientOrder();
        order.setUserDetails(userEmail);
        order.setOrderDate(OffsetDateTime.now());

        cart.forEach((product, quantity) -> order.addProductToOrder(product, quantity, OffsetDateTime.now()));
        shoppingCartService.clearShoppingCart(httpSession);

        return clientOrderRepository.save(order);
    }

}
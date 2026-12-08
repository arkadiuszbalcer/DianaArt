package pl.javastart.dianaart.data.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pl.javastart.dianaart.data.entities.ProductEntity;
import pl.javastart.dianaart.data.errorsHandler.NotFoundException;
import pl.javastart.dianaart.data.models.Product;
import pl.javastart.dianaart.data.repositories.ProductRepositoryy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductServicee {
    private final ProductRepositoryy productRepositoryy;

    //Szukasz wszystkich zapisanych produktów w bazie danych ale  punktem wyjścia jest Product by aktualizować iformacje na fronice
    public List<Product> findFilteredProducts(String filterProducts) {
        //Tworzysz pustą Listę by móc dodać tam znalezione produkty
        List<Product> products = new ArrayList<>();
        //Dodaje If else bo ktoś może szukać konkretnego produktu
        if (StringUtils.hasLength(filterProducts)) {
            ProductEntity product = this.productRepositoryy.findByNameContainingIgnoreCase(filterProducts);
            products.add(this.translateDbToWeb(product));
        } else {
            //Używasz interfejsu by przeiterować przez liste encji każdą encję do dajesz do Listy Poducts
            Iterable<ProductEntity> entities = this.productRepositoryy.findAll();
            entities.forEach(entitie -> {products.add(this.translateDbToWeb(entitie));
            });
        }
        // Jeśli nikt nie szuka konkretnego produktu to zwracasz wszystkie produkty lub wybrany produkt zalezy od wybory
        return products;
    }
    public Product findProduct(Long id){
        Optional<ProductEntity> optional = productRepositoryy.findById(id);
        if(optional.isEmpty()){
            throw new NotFoundException("Product with id not found");
        }
        return translateDbToWeb(optional.get());
    }

    public Product createOrUpdate(Product product){
        ProductEntity productEntity = this.translateWebToDv(product);
        productEntity = this.productRepositoryy.save(productEntity);
        return translateDbToWeb(productEntity);
    }

    public void deleteProduct(Long id){
        this.productRepositoryy.deleteById(id);
    }
    private  Product translateDbToWeb(ProductEntity entity){
        return new Product(
                entity.getProductId(),
                entity.getName(),
                entity.getPrice(),
                entity.getVendorId()
        );
    }
    private ProductEntity translateWebToDv(Product product) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProductId(product.getProductId());
        productEntity.setName(product.getName());
        productEntity.setPrice(product.getPrice());
        productEntity.setVendorId(product.getVendorID());
        return productEntity;
    }
}

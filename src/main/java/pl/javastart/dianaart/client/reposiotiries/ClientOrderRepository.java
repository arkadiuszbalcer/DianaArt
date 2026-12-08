package pl.javastart.dianaart.client.reposiotiries;
import org.springframework.data.repository.CrudRepository;
import pl.javastart.dianaart.client.entity.ClientOrder;

public interface ClientOrderRepository extends CrudRepository<ClientOrder, Long> {
}
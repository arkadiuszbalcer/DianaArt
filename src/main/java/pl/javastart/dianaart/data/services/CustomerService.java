package pl.javastart.dianaart.data.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pl.javastart.dianaart.data.entities.CustomerEntity;
import pl.javastart.dianaart.data.errorsHandler.NotFoundException;
import pl.javastart.dianaart.data.models.Customer;
import pl.javastart.dianaart.data.repositories.CustomerRepository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CustomerService {
private final CustomerRepository customerRepository;


    public List<Customer> getAllCustomers(String filterCustomer){
        List<Customer>customers = new ArrayList<>();
        if(StringUtils.hasLength(filterCustomer)){
            CustomerEntity customer = customerRepository.findByEmail(filterCustomer);
            customers.add(this.translateDbToWeb(customer));
        }else {
            Iterable<CustomerEntity> entities = this.customerRepository.findAll();
            entities.forEach(entity -> {
                customers.add(this.translateDbToWeb(entity));
            });
        }
        return customers;
    }

    public Customer getCustomer(Long id){
        Optional<CustomerEntity> optional = customerRepository.findById(id);
        if(optional.isEmpty()){
            throw new NotFoundException("customer not found with id");
        }
        return this.translateDbToWeb(optional.get());
    }

    public Customer createOrUpdate(Customer customer){
        CustomerEntity entity = this.translateWebToDb(customer);
        entity = this.customerRepository.save(entity);
        return  translateDbToWeb(entity);
    }

    public void deleteCustomer(Long id){
        this.customerRepository.deleteById(id);
    }
private CustomerEntity translateWebToDb(Customer customer){
        CustomerEntity entity = new CustomerEntity();
        entity.setId(customer.customerId);
        entity.setFirstName(customer.getFirstName());
        entity.setLastName(customer.getLastName());
        entity.setEmail(customer.getEmail());
        entity.setPhone(customer.getPhoneNumber());
        entity.setAddress(customer.getAddress());
        return entity;
    }

private Customer translateDbToWeb(CustomerEntity entity){
        return new Customer(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getAddress());
    }
}

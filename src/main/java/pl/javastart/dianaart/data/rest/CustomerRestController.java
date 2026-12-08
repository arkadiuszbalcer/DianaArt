package pl.javastart.dianaart.data.rest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.javastart.dianaart.data.errorsHandler.BadRequestException;
import pl.javastart.dianaart.data.models.Customer;
import pl.javastart.dianaart.data.services.CustomerService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/customers")
public class CustomerRestController {
    private final CustomerService customerService;

    @GetMapping
    public List<Customer> getAllCustomers(@RequestParam(name = "email", required = false) String email) {
        return customerService.getAllCustomers(email);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createOrUpdate(customer);
    }

    @GetMapping("/{id}")
    public Customer findCustomer(@PathVariable("id") Long id) {
        return customerService.getCustomer(id);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable("id") Long id, @RequestBody Customer customer) {
        if (id != customer.getCustomerId()) {
            throw new BadRequestException("Ids do not match");
        }
        return customerService.createOrUpdate(customer);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.RESET_CONTENT)
    public void deleteCustomer(@PathVariable("id") Long id) {
        customerService.deleteCustomer(id);
    }
}
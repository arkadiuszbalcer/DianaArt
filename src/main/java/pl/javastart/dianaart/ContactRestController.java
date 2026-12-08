package pl.javastart.dianaart;

import org.springframework.web.bind.annotation.*;
import pl.javastart.dianaart.contact.entity.Contact;
import pl.javastart.dianaart.contact.repository.ContactRepository;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "*")
public class
ContactRestController {

    private final ContactRepository contactRepository;

    public ContactRestController(ContactRepository contactRepository){
        this.contactRepository = contactRepository;
    }

    @GetMapping
    private List<Contact> getAllContacts(){
        return
    contactRepository.findAll();

    }
}

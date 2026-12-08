package pl.javastart.dianaart.contact;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pl.javastart.dianaart.contact.entity.Contact;
import pl.javastart.dianaart.contact.repository.ContactRepository;

@Component
public class InMemoryContactRepositoryImpl implements CommandLineRunner {
    private final ContactRepository contactRepository;

    public InMemoryContactRepositoryImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public void run(String... strings) throws Exception {
        this.contactRepository.save(new Contact("Emma","Henri","emma@we.com"));
        System.out.println(contactRepository.findAll());
    }
}

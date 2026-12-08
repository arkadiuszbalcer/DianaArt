package pl.javastart.dianaart.contact.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.javastart.dianaart.contact.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}

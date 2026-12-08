package pl.javastart.dianaart;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.javastart.dianaart.user.services.UserService;
import pl.javastart.dianaart.user.dto.UserRegistrationDto;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RegistrationJsonController {
private final UserService userService;

public RegistrationJsonController(UserService userService){
    this.userService = userService;
}

    @PostMapping("/registration")
    public ResponseEntity<?> registerUser(@RequestBody @Valid UserRegistrationDto userRegistrationDto) {
        try {
            userService.registerUserWithDefaultRole(userRegistrationDto);

            return ResponseEntity.ok().body(Map.of("message", "Rejestracja zakończona sukcesem"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Błąd rejestracji: email już istnieje"));
        }
    }
}

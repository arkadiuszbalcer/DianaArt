package pl.javastart.dianaart.user.services;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.javastart.dianaart.user.UserCredentialsDtoMapper;
import pl.javastart.dianaart.user.dto.UserCredentialsDto;
import pl.javastart.dianaart.user.dto.UserDto;
import pl.javastart.dianaart.user.dto.UserRegistrationDto;
import pl.javastart.dianaart.user.entities.User;
import pl.javastart.dianaart.user.entities.UserRole;
import pl.javastart.dianaart.user.repositories.UserRepository;
import pl.javastart.dianaart.user.repositories.UserRoleRepository;

import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserService {
    private static final String DEFAULT_USER_ROLE = "USER";
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;


    public Optional<UserCredentialsDto> findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(UserCredentialsDtoMapper::mapEntityToUserCredentialsDto);
    }

    @Transactional
    public void registerUserWithDefaultRole(UserRegistrationDto userRegistration) {
        UserRole defaultRole = userRoleRepository.findByName(DEFAULT_USER_ROLE).orElseThrow();
        User user = new User();
        user.setEmail(userRegistration.getEmail());
        user.setPassword(passwordEncoder.encode(userRegistration.getPassword()));
        user.getRoles().add(defaultRole);
        userRepository.save(user);
    }

    private UserDto mapUserToUserDto(User user){
        return UserDto.builder()
                .email(user.getEmail())
                .roles(user.getRoles().stream()
                        .map(UserRole ::getName)
                        .collect(Collectors.toSet()))
                .build();
    }

}
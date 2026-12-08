package pl.javastart.dianaart.user;
import pl.javastart.dianaart.user.dto.UserCredentialsDto;
import pl.javastart.dianaart.user.dto.UserDto;
import pl.javastart.dianaart.user.entities.User;
import pl.javastart.dianaart.user.entities.UserRole;

import java.util.Set;
import java.util.stream.Collectors;

public class UserCredentialsDtoMapper {
    public static UserCredentialsDto mapEntityToUserCredentialsDto(User user){
        return UserCredentialsDto.builder()
                .email(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRoles().stream().map(UserRole::getName).collect(Collectors.toSet()))
                .build();
    }
}
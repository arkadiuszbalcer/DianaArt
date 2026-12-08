package pl.javastart.dianaart.user.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Builder
@Getter
@Setter
@AllArgsConstructor
public class UserDto {
    private final String email;
    private final Set<String> roles;

}
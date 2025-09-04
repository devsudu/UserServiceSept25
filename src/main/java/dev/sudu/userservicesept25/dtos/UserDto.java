package dev.sudu.userservicesept25.dtos;

import dev.sudu.userservicesept25.models.Role;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDto {
    private Long userId;
    private String email;
    private List<Role> roles;
}

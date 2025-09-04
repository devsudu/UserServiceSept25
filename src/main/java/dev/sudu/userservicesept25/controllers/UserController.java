package dev.sudu.userservicesept25.controllers;

import dev.sudu.userservicesept25.dtos.LoginRequestDto;
import dev.sudu.userservicesept25.dtos.SignUpRequestDto;
import dev.sudu.userservicesept25.dtos.TokenDto;
import dev.sudu.userservicesept25.dtos.UserDto;
import dev.sudu.userservicesept25.models.User;
import dev.sudu.userservicesept25.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public UserDto signUp(@RequestBody SignUpRequestDto signUpRequestDto){
        User user = userService.signUp(
                signUpRequestDto.getName(),
                signUpRequestDto.getEmail(),
                signUpRequestDto.getPassword()
        );

        return User.from(user);
    }

    @PostMapping("/login")
    public TokenDto login(@RequestBody LoginRequestDto loginRequestDto){
        return null;
    }

    @GetMapping("/validate/{tokenValue}")
    public UserDto validateToken(@PathVariable("tokenValue") String tokenValue){
        return null;
    }

    @PutMapping("/logout/{tokenValue}")
    public Boolean logout(@PathVariable("tokenValue") String tokenValue){
        return null;
    }
}

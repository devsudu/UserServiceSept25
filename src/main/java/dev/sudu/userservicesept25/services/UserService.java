package dev.sudu.userservicesept25.services;

import dev.sudu.userservicesept25.models.Token;
import dev.sudu.userservicesept25.models.User;

public interface UserService {
    User signUp(String name, String email, String password);

    Token login(String email, String password);

    User validateToken(String tokenValue);

    User logout(String tokenValue);
}

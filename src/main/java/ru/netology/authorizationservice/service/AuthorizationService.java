package ru.netology.authorizationservice.service;

import ru.netology.authorizationservice.Entities.User;
import ru.netology.authorizationservice.Exception.InvalidCredentials;
import ru.netology.authorizationservice.Exception.UnauthorizedUser;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.authorizationservice.Enum.Authorities;
import ru.netology.authorizationservice.repository.UserRepository;

import java.util.List;
@AllArgsConstructor
@Service
public class AuthorizationService {
    UserRepository userRepository;



    public List<Authorities> getAuthorities(User user) {
        if (isEmpty(user.getName()) || isEmpty(user.getPassword())) {
            throw new InvalidCredentials("User name or password is empty");
        }
        List<Authorities> userAuthorities = userRepository.getUserAuthorities(user);
        if (isEmpty(userAuthorities)) {
            throw new UnauthorizedUser("Unknown user " + user);
        }
        return userAuthorities;
    }

    private boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private boolean isEmpty(List<?> str) {
        return str == null || str.isEmpty();
    }
}

package ru.netology.authorizationservice.repository;

import org.springframework.stereotype.Repository;
import ru.netology.authorizationservice.Entities.User;
import ru.netology.authorizationservice.Enum.Authorities;

import java.util.List;
@Repository
public class UserRepository {

    public List<Authorities>getUserAuthorities(User user){
        if ("admin".equals(user.getName()) && "123admin".equals(user.getPassword())){
            return List.of(Authorities.READ,Authorities.WRITE,Authorities.DELETE);
        }else return List.of();
    }
}

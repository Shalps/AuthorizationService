package ru.netology.authorizationservice.repository;

import org.springframework.stereotype.Repository;
import ru.netology.authorizationservice.Enum.Authorities;

import java.util.List;
@Repository
public class UserRepository {
    public List<Authorities>getUserAuthorities(String user,String password){
        if ("admin".equals(user) && "123admin".equals(password)){
            return List.of(Authorities.READ,Authorities.WRITE,Authorities.DELETE);
        }else return List.of();
    }
}

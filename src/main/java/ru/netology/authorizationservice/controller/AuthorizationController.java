package ru.netology.authorizationservice.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.authorizationservice.Annotation.FromReq;
import ru.netology.authorizationservice.Entities.User;
import ru.netology.authorizationservice.Enum.Authorities;
import ru.netology.authorizationservice.service.AuthorizationService;

import java.util.List;
@AllArgsConstructor
@RestController
public class AuthorizationController {

   private   AuthorizationService service;


    @GetMapping("/authorize")
    public List<Authorities> getAuthorities(@Valid @FromReq User user) {
        return service.getAuthorities(user);
    }
}

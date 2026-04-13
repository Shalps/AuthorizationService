package ru.netology.authorizationservice.Entities;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class User {

   private String name;


   private String password;
}

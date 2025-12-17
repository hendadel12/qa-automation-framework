package com.lab.swag.utils;

import com.github.javafaker.Faker;
import com.lab.swag.objects.User;

public class UserUtils {

    public static User generateRandomUser() {
        String firstName = new Faker().name().firstName();
        String lastName = new Faker().name().lastName();
        String email = new Faker().internet().emailAddress();
        String password = "123456789";
        String confirmPassword = "123456789";

        User user = new User(firstName, lastName, email, password, confirmPassword);
        return user;
    }
}

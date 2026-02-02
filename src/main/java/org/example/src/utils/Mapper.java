package org.example.src.utils;

import org.example.src.data.model.User;
import org.example.src.dto.request.RegisterUserRequest;

public class Mapper {
    public static User map(RegisterUserRequest request) {
         return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

}

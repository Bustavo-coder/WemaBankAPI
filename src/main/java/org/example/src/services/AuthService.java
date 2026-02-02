package org.example.src.services;

import org.example.src.dto.request.RegisterUserRequest;
import org.example.src.dto.response.RegisterUserResponse;

public interface AuthService {
    RegisterUserResponse register(RegisterUserRequest request);
}

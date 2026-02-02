package org.example.src.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
public class RegisterUserRequest {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String AccountType;
}

package com.example.dto;

import com.example.payload.StartsWithRupsa;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class UserDto {
    private Long id;
    @NotEmpty(message = "u must supply first name")
    @StartsWithRupsa(message="eta amr message R ditei hbe")
    private String firstName;
    @NotEmpty(message = "u should not keep last name empty")
    private String lastName;
    @NotEmpty(message = "Email must contain @ character")
    @Email
    private String email;
}

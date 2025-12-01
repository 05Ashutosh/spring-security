package com.ashu.learning.dto.auth.registration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationRequestDTO {

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
}

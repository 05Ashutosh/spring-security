package com.ashu.learning.dto.auth.registration;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationResponseDTO {

    private Long id;
    private String username;

    private String message;
}

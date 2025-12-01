package com.ashu.learning.dto.auth.login;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {

    private String jwt;
    private Long id;
}

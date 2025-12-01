package com.ashu.learning.controller;

import com.ashu.learning.dto.auth.login.LoginRequestDTO;
import com.ashu.learning.dto.auth.login.LoginResponseDTO;
import com.ashu.learning.dto.auth.otp.VerifyOtpRequest;
import com.ashu.learning.dto.auth.registration.RegistrationRequestDTO;
import com.ashu.learning.dto.auth.registration.RegistrationResponseDTO;
import com.ashu.learning.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// What Configuration mean does it mean we can get object of this
@RestController
@RequestMapping("/public/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponseDTO> register(
        @RequestBody RegistrationRequestDTO registrationRequestDTO
    ) {
        return ResponseEntity.ok(authService.register(registrationRequestDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
        @RequestBody LoginRequestDTO loginRequestDTO
    ) {
        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verfiOtp(@RequestBody VerifyOtpRequest request) {
        return ResponseEntity.ok(authService.verifyOtp(request));
    }
}

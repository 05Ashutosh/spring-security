package com.ashu.learning.controller;

import com.ashu.learning.dto.auth.login.LoginRequestDTO;
import com.ashu.learning.dto.auth.login.LoginResponseDTO;
import com.ashu.learning.dto.auth.otp.VerifyOtpRequest;
import com.ashu.learning.dto.auth.registration.RegistrationRequestDTO;
import com.ashu.learning.dto.auth.registration.RegistrationResponseDTO;
import com.ashu.learning.security.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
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
@Tag(name = "AuthController", description = "Authentication APIs")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(
        summary = "RegistrationApi",
        description = "Registers a new user with username, email, password, and sends an OTP for verification"
    )
    public ResponseEntity<RegistrationResponseDTO> register(
        @RequestBody RegistrationRequestDTO registrationRequestDTO
    ) {
        return ResponseEntity.ok(authService.register(registrationRequestDTO));
    }

    @PostMapping("/login")
    @Operation(
        summary = "Login API",
        description = "Authentication user and returns acccess & refresh tokens"
    )
    public ResponseEntity<LoginResponseDTO> login(
        @RequestBody LoginRequestDTO loginRequestDTO
    ) {
        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }

    @PostMapping("/verify-otp")
    @Operation(
        summary = "Verify OTP API",
        description = "Verfies the OTP sent to the user's email"
    )
    public ResponseEntity<?> verfiyOtp(@RequestBody VerifyOtpRequest request) {
        return ResponseEntity.ok(authService.verifyOtp(request));
    }

    @PostMapping("/refresh-token")
    @Operation(
        summary = "Refresh Token API",
        description = "Refreshes access token using a valid refresh token"
    )
    public ResponseEntity<?> refresh(HttpServletRequest request) {
        return ResponseEntity.ok(authService.verifyRefreshToken(request));
    }
}

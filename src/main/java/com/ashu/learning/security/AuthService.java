package com.ashu.learning.security;

import com.ashu.learning.dto.auth.login.LoginRequestDTO;
import com.ashu.learning.dto.auth.login.LoginResponseDTO;
import com.ashu.learning.dto.auth.otp.VerifyOtpRequest;
import com.ashu.learning.dto.auth.registration.RegistrationRequestDTO;
import com.ashu.learning.dto.auth.registration.RegistrationResponseDTO;
import com.ashu.learning.models.User;
import com.ashu.learning.repository.UserRepository;
import com.ashu.learning.utils.MailUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthUtil authUtil;
    private final AuthenticationManager authenticationManager;
    private final MailUtil mailUtil;

    public RegistrationResponseDTO register(
        RegistrationRequestDTO registrationRequestDTO
    ) {
        User user = userRepository
            .findByUsername(registrationRequestDTO.getUsername())
            .orElse(null);

        if (user != null) {
            throw new IllegalArgumentException("User already exits");
        }

        User newUser = userRepository.save(
            User.builder()
                .username(registrationRequestDTO.getUsername())
                .password(
                    passwordEncoder.encode(registrationRequestDTO.getPassword())
                )
                .firstName(registrationRequestDTO.getFirstName())
                .lastName(registrationRequestDTO.getLastName())
                .email(registrationRequestDTO.getEmail())
                .isVerified(false)
                .isEnabled(false)
                .build()
        );

        mailUtil.createOtpForUser(newUser);
        return new RegistrationResponseDTO(
            newUser.getId(),
            newUser.getUsername(),
            "Registration Successful"
        );
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequestDTO.getUsername(),
                loginRequestDTO.getPassword()
            )
        );
        User user = (User) authentication.getPrincipal();
        // if (!user.isEnabled()) {
        //     throw new RuntimeException("Not Verified");
        // }
        // Specifically, DaoAuthenticationProvider calls:

        // userDetails.isAccountNonLocked()
        // userDetails.isAccountNonExpired()
        // userDetails.isCredentialsNonExpired()
        // userDetails.isEnabled()   <--- THIS ONE and check  so there is no need of manully cheking it
        String token = authUtil.generateAccessToken(user);
        return new LoginResponseDTO(token, user.getId());
    }

    public boolean verifyOtp(VerifyOtpRequest request) {
        User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

        return mailUtil.verifyOtp(user, request.getOtp());
    }

    public void resendOtp(String email) {
        User user = userRepository
            .findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        mailUtil.resendOtp(user);
    }
}

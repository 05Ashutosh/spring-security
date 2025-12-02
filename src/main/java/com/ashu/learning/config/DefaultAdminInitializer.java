package com.ashu.learning.config;

import com.ashu.learning.models.User;
import com.ashu.learning.models.enums.Role;
import com.ashu.learning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DefaultAdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isPresent()) {
            return;
        }

        User admin = User.builder()
            .username("admin")
            .password(passwordEncoder.encode("admin123"))
            .email("admin@gmail.com")
            .role(Role.ROLE_ADMIN)
            .isEnabled(true)
            .isVerified(true)
            .firstName("Default")
            .lastName("Admin")
            .build();
        userRepository.save(admin);
        log.info("Default admin created: username='admin' password='admin123'");
    }
}

package com.ashu.learning.utils;

import com.ashu.learning.models.User;
import com.ashu.learning.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailUtil {

    private final UserRepository userRepository;
    private final JavaMailSender mailSender;
    private static final int OTP_EXPIRY_MINUTES = 5;

    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    public void createOtpForUser(User user) {
        String otp = generateOtp();
        user.setOtpCode(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES));
        userRepository.save(user);

        sendOtpEmail(user, otp);
    }

    public void sendOtpEmail(User user, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Email Verification OTP");
        message.setText(
            "Your OTP for email verification is: " +
                otp +
                "\n\nThis OTP will expire in " +
                OTP_EXPIRY_MINUTES +
                " minutes." +
                "\n\nIf you didn't request this, please ignore this email."
        );
        mailSender.send(message);
    }

    public boolean verifyOtp(User user, String otp) {
        if (user.getOtpCode() == null || user.getOtpExpiry() == null) {
            return false;
        }

        if (LocalDateTime.now().isAfter(user.getOtpExpiry())) {
            return false;
        }

        if (user.getOtpCode().equals(otp)) {
            user.setVerified(true);
            user.setEnabled(true);
            user.setOtpCode(null);
            user.setOtpExpiry(null);
            userRepository.save(user);
            return true;
        }

        return false;
    }

    public void resendOtp(User user) {
        if (user.isVerified()) {
            throw new RuntimeException("User is already verfied");
        }
        createOtpForUser(user);
    }
}

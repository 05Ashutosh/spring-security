package com.ashu.learning.services;

import com.ashu.learning.models.RefreshTokenModel;
import com.ashu.learning.models.User;
import com.ashu.learning.repository.RefreshTokenRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    public final boolean saveRefreshToken(User user, String refreshToken) {
        refreshTokenRepository.save(
            RefreshTokenModel.builder()
                .expiryDateTime(LocalDateTime.now().plusDays(30))
                .token(refreshToken)
                .user(user)
                .build()
        );
        return true;
    }

    @Scheduled(cron = "0 0 * * * *") //every hour
    public final void cleanupExpiredToken() {
        LocalDateTime time = LocalDateTime.now();
        refreshTokenRepository.deleteByExpiryDateTimeBefore(time);
        log.info("Expired refresh toeken cleaned! {}", time);
    }

    // // user logout
    // public final boolean deleteToken(User user) {
    //     // refreshTokenRepository
    //     return true;
    // }
}

package com.ashu.learning.repository;

import com.ashu.learning.models.RefreshTokenModel;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokenRepository
    extends JpaRepository<RefreshTokenModel, Long> {
    void deleteByExpiryDateTimeBefore(LocalDateTime now);
    Optional<RefreshTokenModel> findByToken(String token);
}

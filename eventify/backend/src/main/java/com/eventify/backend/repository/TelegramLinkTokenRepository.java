package com.eventify.backend.repository;

import com.eventify.backend.entity.TelegramLinkTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TelegramLinkTokenRepository extends JpaRepository<TelegramLinkTokenEntity, Long> {

    Optional<TelegramLinkTokenEntity> findByTokenAndUsedFalse(String token);
}

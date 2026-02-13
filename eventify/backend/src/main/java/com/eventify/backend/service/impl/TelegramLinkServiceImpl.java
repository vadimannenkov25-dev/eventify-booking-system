package com.eventify.backend.service.impl;

import com.eventify.backend.config.bot.TelegramBotProperties;
import com.eventify.backend.entity.TelegramLinkTokenEntity;
import com.eventify.backend.repository.TelegramLinkTokenRepository;
import com.eventify.backend.security.currentuser.CurrentUser;
import com.eventify.backend.service.TelegramLinkService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class TelegramLinkServiceImpl implements TelegramLinkService {

    private final TelegramLinkTokenRepository tokenRepository;
    private final CurrentUser currentUser;
    private final TelegramBotProperties properties;

    @Override
    public String generateLink() {
        TelegramLinkTokenEntity entity = new TelegramLinkTokenEntity();
        entity.setUserId(currentUser.getId());
        entity.setToken(generateToken());
        entity.setExpiresAt(OffsetDateTime.now().plusMinutes(10));

        tokenRepository.save(entity);

        return "https://t.me/" + properties.getUsername() + "?start=" + entity.getToken();
    }

    private String generateToken() {
        return "TG-" + UUID.randomUUID().toString().substring(0, 8);
    }
}

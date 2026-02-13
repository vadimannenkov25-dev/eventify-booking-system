package com.eventify.backend.bot;

import com.eventify.backend.entity.TelegramLinkTokenEntity;
import com.eventify.backend.entity.UserEntity;
import com.eventify.backend.handler.exception.auth.UserNotFoundException;
import com.eventify.backend.handler.exception.bot.ExpiredTokenException;
import com.eventify.backend.handler.exception.bot.InvalidTokenException;
import com.eventify.backend.repository.TelegramLinkTokenRepository;
import com.eventify.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class TelegramLinkProcessor {

    private final TelegramLinkTokenRepository tokenRepository;
    private final UserRepository userRepository;

    public void process(String token, Long chatId) {
        TelegramLinkTokenEntity linkToken =
                tokenRepository.findByTokenAndUsedFalse(token)
                        .orElseThrow(InvalidTokenException::new);

        if (linkToken.getExpiresAt().isBefore(OffsetDateTime.now())) {
            throw new ExpiredTokenException();
        }

        UserEntity user = userRepository.findById(linkToken.getUserId())
                .orElseThrow(UserNotFoundException::new);

        user.setTelegramChatId(chatId);
        linkToken.setUsed(true);
        userRepository.save(user);
        tokenRepository.save(linkToken);
    }
}

package com.eventify.backend.config.bot;

import com.eventify.backend.bot.EventifyTelegramBot;
import com.eventify.backend.handler.exception.bot.BotUsernameException;
import com.eventify.backend.handler.exception.bot.InvalidTokenException;
import com.eventify.backend.handler.exception.bot.TelegramSendMessageException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.GetMe;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class TelegramBotConfig {

    private final TelegramBotProperties properties;

    @Bean
    public TelegramBotsApi telegramBotsApi(EventifyTelegramBot bot) {
        if (properties.getToken() == null || properties.getToken().isEmpty()) {
            throw new InvalidTokenException();
        }
        if (properties.getUsername() == null || properties.getUsername().isEmpty()) {
            throw new BotUsernameException();
        }
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);

            bot.execute(new GetMe());

            log.info("✅ Telegram Bot SUCCESSFULLY registered!");

            return botsApi;
        } catch (TelegramApiException e) {
            log.error("❌ FAILED to register Telegram bot", e);
            throw new TelegramSendMessageException();
        }
    }
}

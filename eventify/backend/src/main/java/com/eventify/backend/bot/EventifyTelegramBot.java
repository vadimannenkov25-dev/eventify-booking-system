package com.eventify.backend.bot;

import com.eventify.backend.config.bot.TelegramBotProperties;
import com.eventify.backend.handler.exception.bot.TelegramSendMessageException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventifyTelegramBot extends TelegramLongPollingBot {

    private final TelegramLinkProcessor linkProcessor;
    private final TelegramBotProperties properties;

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return;

        String text = update.getMessage().getText();

        if (text.startsWith("/start")) {
            String[] parts = text.split(" ");
            if (parts.length == 2) {
                linkProcessor.process(
                        parts[1],
                        update.getMessage().getChatId()
                );
                send(update.getMessage().getChatId(),
                        "✅ Telegram успешно привязан");
            } else {
                send(update.getMessage().getChatId(),
                        "❗ Ошибка привязки Telegram\nПовторите попытку.");
            }
        }
    }

    @Override
    public String getBotUsername() {
        return properties.getUsername();
    }

    @Override public String getBotToken() {
        return properties.getToken();
    }

    private void send(Long chatId, String text) {
        try {
            execute(new SendMessage(chatId.toString(), text));
        } catch (TelegramApiException e) {
            throw new TelegramSendMessageException();
        }
    }
}

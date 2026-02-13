package com.eventify.backend.bot;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelegramNotificationService {

    private final EventifyTelegramBot bot;

    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 500;

    @Async
    public void notify(Long chatId, String text) {
        if (chatId == null) {
         log.debug("Skip telegram notify: chatId is null");
         return;
        }

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                bot.execute(new SendMessage(chatId.toString(), text));
                return;
            } catch (TelegramApiException e) {
                log.debug(
                        "Telegram send failed (attempt {}/{}), chatId={}, message={}",
                        attempt,
                        MAX_RETRIES,
                        chatId,
                        e.getMessage()
                );

                if (attempt == MAX_RETRIES) {
                    log.debug(
                            "Telegram message permanently failed after {} attempts, chatId={}",
                            MAX_RETRIES,
                            chatId,
                            e
                    );
                } else {
                    try {
                        Thread.sleep(RETRY_DELAY_MS);
                    } catch (InterruptedException ignored) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        }
    }
}

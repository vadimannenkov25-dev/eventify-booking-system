CREATE TABLE telegram_link_tokens (
    id BIGSERIAL PRIMARY KEY,
    token VARCHAR(255) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    expires_at TIMESTAMPTZ NOT NULL,
    used BOOLEAN NOT NULL
);

CREATE INDEX idx_telegram_link_tokens_user_id
    ON telegram_link_tokens(user_id);

CREATE INDEX idx_telegram_link_tokens_token
    ON telegram_link_tokens(token);
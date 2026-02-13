CREATE TABLE notification_preferences (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    notify_new_events BOOLEAN NOT NULL,
    notify_upcoming BOOLEAN NOT NULL,
    notify_before_hours INTEGER,

    CONSTRAINT fk_notification_preferences_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);
INSERT INTO users (email, password, role)
SELECT 'admin@example.com',
       '$2a$12$GO7Mm7RILM0wcLBRkXCrgOZP.rzVCN4f2mNVbr0Ox.aXlKmjxeVu.', -- admin123
       'ADMIN'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'admin@example.com'
);

DO $$
BEGIN
    EXECUTE 'ALTER DATABASE ' || current_database() ||
            ' SET timezone TO ''Europe/Moscow''';
EXCEPTION WHEN OTHERS THEN
    RAISE NOTICE 'Could not set timezone: %', SQLERRM;
END $$;
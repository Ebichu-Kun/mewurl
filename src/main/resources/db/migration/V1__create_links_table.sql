CREATE TABLE links (
                       id         BIGSERIAL PRIMARY KEY,
                       short_code VARCHAR(30) UNIQUE,
                       long_url   VARCHAR(2048) NOT NULL,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                       expires_at TIMESTAMPTZ
);
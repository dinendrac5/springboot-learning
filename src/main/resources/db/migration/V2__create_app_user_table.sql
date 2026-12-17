create table bizflow.app_user(
    id UUID PRIMARY KEY,
    email varchar NOT NULL UNIQUE,
    password varchar NOT NULL,
    role varchar NOT NULL,
    enabled boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT current_timestamp
)
CREATE TABLE artists (
    id BIGINT GENERATED ALWAYS
        AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMPTZ
        NOT NULL DEFAULT now()
);

CREATE TABLE albums (
    id BIGINT GENERATED ALWAYS
        AS IDENTITY PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    artist_id BIGINT NOT NULL REFERENCES artists(id) ,
    release_year INTEGER,
    created_at TIMESTAMPTZ
        NOT NULL DEFAULT now(),
    UNIQUE (artist_id, title)
);

CREATE TABLE tracks (
    id BIGINT GENERATED ALWAYS
        AS IDENTITY PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    album_id BIGINT NOT NULL REFERENCES albums(id),
    track_number INTEGER,
    disc_number INTEGER DEFAULT 1 NOT NULL,
    duration_seconds INTEGER,
    file_path VARCHAR(1024) NOT NULL UNIQUE,
    file_size BIGINT NOT NULL,
    created_at TIMESTAMPTZ
        NOT NULL DEFAULT now()
);
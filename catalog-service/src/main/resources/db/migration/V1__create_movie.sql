CREATE TABLE movie (
    id               BIGINT        NOT NULL AUTO_INCREMENT,
    title            VARCHAR(150)  NOT NULL,
    language         VARCHAR(30)   NOT NULL,
    genre            VARCHAR(50)   NOT NULL,
    duration_minutes INT           NOT NULL,
    certificate      VARCHAR(5)    NOT NULL,
    release_date     DATE          NOT NULL,
    description      VARCHAR(1000) NULL,
    active           BOOLEAN       NOT NULL DEFAULT TRUE,
    created_at       DATETIME(6)   NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_movie_title_language UNIQUE (title, language),
    CONSTRAINT ck_movie_duration CHECK (duration_minutes BETWEEN 30 AND 300)
);

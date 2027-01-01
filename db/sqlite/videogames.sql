DROP TABLE IF EXISTS video_games;

CREATE TABLE video_games (
    id INTEGER PRIMARY KEY,
    title TEXT NOT NULL,
    genre TEXT NOT NULL,
    year INTEGER NOT NULL,
    rating REAL NOT NULL
);

INSERT INTO video_games (title, genre, year, rating) VALUES
    ('The Witcher 3: Wild Hunt', 'RPG', 2015, 9.5),
    ('Super Mario Odyssey', 'Platform', 2017, 9.4),
    ('Elden Ring', 'RPG', 2022, 9.3),
    ('Portal 2', 'Puzzle', 2011, 9.2),
    ('Hollow Knight', 'Platform', 2017, 9.0),
    ('Final Fantasy VII', 'RPG', 1997, 9.1),
    ('The Legend of Zelda: Breath of the Wild', 'Adventure', 2017, 9.7),
    ('Celeste', 'Platform', 2018, 8.9);

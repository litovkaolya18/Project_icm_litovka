-- Сброс ID для таблицы movie, если она пустая
CALL IF((SELECT COUNT(*) FROM movie) = 0, 'ALTER TABLE movie ALTER COLUMN id RESTART WITH 1', NULL);

-- Сброс ID для таблицы director, если она пустая
CALL IF((SELECT COUNT(*) FROM director) = 0, 'ALTER TABLE director ALTER COLUMN id RESTART WITH 1', NULL);

-- Сброс ID для таблицы genre, если она пустая
CALL IF((SELECT COUNT(*) FROM genre) = 0, 'ALTER TABLE genre ALTER COLUMN id RESTART WITH 1', NULL);

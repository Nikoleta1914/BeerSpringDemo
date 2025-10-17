INSERT INTO beers (name, abv) VALUES
                                 ('Heineken', 5.0),
                                 ('Guinness', 4.2),
                                 ('Budweiser', 5.0),
                                 ('Corona', 4.6),
                                 ('Carlsberg', 5.0),
                                 ('Beck''s', 5.0),
                                 ('Kamenitza', 4.4),
                                 ('Zagorka', 4.6),
                                 ('Ariana', 4.1),
                                 ('Tuborg', 5.2),
                                 ('Amstel', 5.0);


INSERT INTO users (username, password, first_name, last_name, email, is_admin)
VALUES ('admin', 'admin123', 'Ivan', 'Petrov', 'admin@example.com', TRUE);


INSERT INTO users (username, password, first_name, last_name, email, is_admin)
VALUES ('maria88', 'maria2024', 'Maria', 'Georgieva', 'maria@example.com', FALSE);

INSERT INTO users (username, password, first_name, last_name, email, is_admin)
VALUES ('georgi99', 'geoPass99', 'Georgi', 'Ivanov', 'georgi@example.com', FALSE);

INSERT INTO users (username, password, first_name, last_name, email, is_admin)
VALUES ('niki07', 'nikiPass07', 'Nikolay', 'Kolev', 'nikolay@example.com', FALSE);

INSERT INTO users (username, password, first_name, last_name, email, is_admin)
VALUES ('petya24', 'petyaPass24', 'Petya', 'Dimitrova', 'petya@example.com', FALSE);
create table beers
(
    beer_id  int auto_increment primary key,
    name   varchar(50)  not null ,
    abv decimal(10, 1)  not null
);

CREATE TABLE users (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password VARCHAR(100) NOT NULL,
                       first_name VARCHAR(50),
                       last_name VARCHAR(50),
                       email VARCHAR(100) NOT NULL UNIQUE,
                       is_admin BOOLEAN DEFAULT FALSE
);

-- 1) Таблица roles
CREATE TABLE IF NOT EXISTS roles (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     name VARCHAR(100) NOT NULL UNIQUE
) ;

-- 2) Join таблица users_roles (many-to-many)
CREATE TABLE IF NOT EXISTS users_roles (
                                           user_id INT NOT NULL,
                                           role_id INT NOT NULL,
                                           PRIMARY KEY (user_id, role_id),
                                           CONSTRAINT fk_users_roles_user
                                               FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                                           CONSTRAINT fk_users_roles_role
                                               FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
) ;

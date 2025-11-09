
-- Таблиця користувачів
DROP TABLE IF EXISTS USERS;
CREATE TABLE USERS (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    city VARCHAR(255),
    street VARCHAR(255)
);

-- Таблиця цукерок
DROP TABLE IF EXISTS CANDY;
CREATE TABLE CANDY (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2),
    available BOOLEAN,
    category_name VARCHAR(255)
);

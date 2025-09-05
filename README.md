http://localhost:8080/swagger-ui/index.html# ссылка на доку swagger

запрос на создание таблиц, вдруг пригодится конечному пользователю)

CREATE TABLE Product (
  id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
  name NVARCHAR(255) NOT NULL,
  description NVARCHAR(255),
  price DECIMAL(10, 2) NOT NULL,
  category NVARCHAR(255),
  date_added DATE,
  status NVARCHAR(10),
  img_data NVARCHAR(MAX)
);

CREATE TABLE Users (
  id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
  username NVARCHAR(255)  NOT NULL,
  user_password NVARCHAR(255) NOT NULL,
  user_role NVARCHAR(255) NOT NULL
);

CREATE TABLE Categories (
  id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
  name NVARCHAR(255) NOT NULL,
  description NVARCHAR(255),
);)

/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  jashanubhi
 * Created: 23 Mar 2026
 */

CREATE TABLE categories (
    category_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    category_name VARCHAR(50) NOT NULL
)

CREATE TABLE dishes (
    dish_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    dish_name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    price DECIMAL(8,2) NOT NULL,
    category_id INT,
    image_url VARCHAR(300),
    date_added DATE DEFAULT CURRENT_DATE,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
)

CREATE TABLE users (
    user_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    is_admin BOOLEAN DEFAULT FALSE
)

CREATE TABLE reviews (
    review_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    dish_id INT NOT NULL,
    user_id INT NOT NULL,
    rating INT NOT NULL,
    comment VARCHAR(500),
    review_date DATE DEFAULT CURRENT_DATE,
    FOREIGN KEY (dish_id) REFERENCES dishes(dish_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
)

INSERT INTO categories (category_name) VALUES ('Starters');
INSERT INTO categories (category_name) VALUES ('Mains');
INSERT INTO categories (category_name) VALUES ('Desserts');
INSERT INTO categories (category_name) VALUES ('Drinks')

INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Bruschetta', 'Toasted bread with fresh tomatoes, basil and olive oil', 6.50, 1, 'bruschetta.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Garlic Prawns', 'Pan-fried king prawns in garlic butter sauce', 8.95, 1, 'prawns.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Grilled Salmon', 'Atlantic salmon with seasonal vegetables and lemon butter', 16.50, 2, 'salmon.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Chicken Parmesan', 'Breaded chicken breast with marinara sauce and mozzarella', 14.95, 2, 'chicken.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Beef Burger', 'Handmade beef patty with cheddar, lettuce, tomato and fries', 12.50, 2, 'burger.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Margherita Pizza', 'Classic pizza with tomato sauce, mozzarella and fresh basil', 11.00, 2, 'pizza.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Chocolate Fondant', 'Warm chocolate cake with a molten centre served with vanilla ice cream', 7.50, 3, 'fondant.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Tiramisu', 'Classic Italian coffee-flavoured layered dessert', 6.95, 3, 'tiramisu.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Fresh Lemonade', 'Homemade lemonade with mint', 3.50, 4, 'lemonade.jpg');
INSERT INTO dishes (dish_name, description, price, category_id, image_url) VALUES ('Espresso', 'Double-shot Italian espresso', 2.50, 4, 'espresso.jpg')

INSERT INTO users (full_name, email, username, password, is_admin) VALUES ('Admin User', 'admin@savour.com', 'admin', 'admin123', TRUE);
INSERT INTO users (full_name, email, username, password, is_admin) VALUES ('John Smith', 'john@email.com', 'john', 'john123', FALSE)

INSERT INTO reviews (dish_id, user_id, rating, comment) VALUES (1, 2, 5, 'Absolutely delicious bruschetta, very fresh!');
INSERT INTO reviews (dish_id, user_id, rating, comment) VALUES (3, 2, 4, 'Salmon was cooked perfectly, great portion size.')
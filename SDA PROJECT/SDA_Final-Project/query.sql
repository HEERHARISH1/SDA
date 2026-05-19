use sdaproject;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('USER', 'OWNER', 'ADMIN') NOT NULL DEFAULT 'USER',
    is_verified BOOLEAN DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS Products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    category VARCHAR(50) NOT NULL,
    owner_id INT NOT NULL,
    availibility TINYINT DEFAULT 1,  -- Added status_active column
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE Rentals (
    rental_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT,
    renter_id INT,
    start_date DATE,
    end_date DATE,
    status ENUM('Pending', 'Approved', 'Declined', 'Returned'),
    FOREIGN KEY (product_id) REFERENCES Products(product_id) ON DELETE CASCADE,
     FOREIGN KEY (renter_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE Feedback (
    Feedback_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT,
    rating INT,
    comment TEXT,
     FOREIGN KEY (product_id) REFERENCES Products(product_id) ON DELETE CASCADE
);

SELECT * from users;
SELECT * from products;

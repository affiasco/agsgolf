-- ALTER USER 'golfproducts'@'localhost' IDENTIFIED BY 'golfproducts';
-- FLUSH PRIVILEGES;

-- Drop the schema if it exists
DROP DATABASE IF EXISTS golf_products;
CREATE DATABASE golf_products;
USE golf_products;

-- Drop table if it exists
DROP TABLE IF EXISTS product;

-- Create Product table (base class)
CREATE TABLE product (
    product_id BIGINT NOT NULL AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    product_description TEXT NOT NULL,
    product_price DECIMAL(10, 2) DEFAULT 0.0,
    product_stock INT DEFAULT 0,
    create_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
	update_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (product_id)
) ENGINE = InnoDB;

-- Drop table if it exists
DROP TABLE IF EXISTS golf_club;

-- Create GolfClub table (inherits from Product)
CREATE TABLE golf_club (
    product_id BIGINT NOT NULL,
    club_loft DOUBLE DEFAULT 0,
    shaft_type ENUM('STIFF', 'REGULAR', 'FLEX'),
    club_length DOUBLE DEFAULT 0,
    club_type ENUM('DRIVER', 'WOOD', 'HYBRID', 'IRON', 'WEDGE', 'PUTTER') NOT NULL,
    PRIMARY KEY (product_id),
    CONSTRAINT fk_golfclub_product FOREIGN KEY (product_id) REFERENCES product(product_id) ON DELETE CASCADE
) ENGINE = InnoDB;

-- Drop table if it exists
DROP TABLE IF EXISTS accessory;

-- Create Accessory table (inherits from Product)
CREATE TABLE accessory (
    product_id BIGINT NOT NULL,
    accessory_type ENUM('APPAREL', 'BALLS', 'TEES', 'GLOVES', 'GPS'),
    PRIMARY KEY (product_id),
    CONSTRAINT fk_accessory_product FOREIGN KEY (product_id) REFERENCES product(product_id) ON DELETE CASCADE
) ENGINE = InnoDB;

-- Drop table if it exists
DROP TABLE IF EXISTS admin;

CREATE TABLE admin (
	user_id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(15) NOT NULL,
    PRIMARY KEY (user_id)
) ENGINE = InnoDB;

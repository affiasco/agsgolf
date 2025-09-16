CREATE USER 'golfproducts' @'localhost' IDENTIFIED BY 'golfproducts';
GRANT ALL PRIVILEGES ON golf_products.* to 'golfproducts' @'localhost';
ALTER USER 'golfproducts' @'localhost' IDENTIFIED WITH mysql_native_password BY 'golfproducts';
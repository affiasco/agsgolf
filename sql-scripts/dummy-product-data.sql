-- Insert dummy products
INSERT INTO product (product_name, product_description, product_price, product_stock)
VALUES 
('Callaway Rogue ST Max Driver', 'High-performance driver with low spin.', 499.0, 10),
('Titleist Pro V1 Balls', 'Tour-level golf balls with exceptional feel.', 55.0, 200),
('TaylorMade P770 Irons', 'Forged irons with compact player profile.', 999.0, 5),
('Nike Golf Polo', 'Moisture-wicking golf polo shirt.', 65.0, 100),
('Ping G425 Hybrid', 'Versatile hybrid for longer distances.', 275.0, 12);

-- Match product_ids manually assuming auto_increment from 1..5
-- Insert dummy golf clubs (based on product_id 1, 3, 5)
INSERT INTO golf_club (product_id, club_loft, shaft_type, club_length, club_type)
VALUES 
(1, 10.5, 'STIFF', 45.0, 'DRIVER'),
(3, 33.0, 'REGULAR', 37.5, 'IRON'),
(5, 19.0, 'FLEX', 42.0, 'HYBRID');

-- Insert dummy accessories (based on product_id 2, 4)
INSERT INTO accessory (product_id, accessory_type)
VALUES 
(2, 'BALLS'),
(4, 'APPAREL');
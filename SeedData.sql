
INSERT INTO sellers (id, name, email) VALUES
(1, 'Alice Smith', 'alice@seller.com'),
(2, 'Bob Johnson', 'bob@seller.com');

INSERT INTO items (id, name, description, price, quantity, seller_id) VALUES
(1, 'Laptop', 'Gaming Laptop 16GB RAM', 1500.00, 10, 1),
(2, 'Phone', 'Smartphone 128GB', 800.00, 20, 1),
(3, 'Headphones', 'Wireless Headphones', 200.00, 15, 2),
(4, 'Monitor', '27 inch 4K Monitor', 400.00, 5, 2);


INSERT INTO buyers (id, name, email) VALUES
(1, 'John Doe', 'john@buyer.com'),
(2, 'Jane Roe', 'jane@buyer.com');


INSERT INTO purchases (id,price_at_purchase,purchased_at,quantity,buyer_id,item_id) VALUES
(1, 25.50, '2025-08-19 10:30:00', 2, 1, 1),
(2, 12.75, '2025-08-19 12:00:00', 1, 2, 2),
(3, 45.00, '2025-08-19 14:15:00', 3, 1, 3);
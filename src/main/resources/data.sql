-- USERS (seed data)
INSERT INTO users (id, username, password)
VALUES
    (1, 'vinay', '1234'),
    (2, 'testuser', 'test123')
    ON CONFLICT (id) DO NOTHING;

-- PRODUCTS (seed data)
INSERT INTO products (id, name, price, uom)
VALUES
    (1, 'Apple', 100, 'KG'),
    (2, 'Banana', 50, 'KG'),
    (3, 'Milk', 30, 'LTR'),
    (4, 'Bread', 40, 'PCS')
    ON CONFLICT (id) DO NOTHING;

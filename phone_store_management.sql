CREATE DATABASE phone_store_management;

-- Bảng product
CREATE TABLE product (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    stock INT NOT NULL
);

-- Bảng customer

CREATE TABLE customer (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'CUSTOMER'
        CHECK (role IN ('ADMIN', 'CUSTOMER')),
    address VARCHAR(255)
);

-- Bảng invoice
CREATE TABLE invoice (
    id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);

-- Bảng invoice_details
CREATE TABLE invoice_details (
    id SERIAL PRIMARY KEY,
    invoice_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (invoice_id) REFERENCES invoice(id),
    FOREIGN KEY (product_id) REFERENCES product(id)
);

INSERT INTO product (name, brand, price, stock) VALUES
    ('iPhone 17 PRO MAX', 'Apple', 37000000.00, 15),
    ('Galaxy S26', 'Samsung', 20990000.00, 20)


INSERT INTO customer (name, phone, email, password, role, address)
VALUES
    ('Nguyễn Văn An', '0901234567', 'an@gmail.com', '123456', 'CUSTOMER', 'Cần Thơ'),

    ('Trần Thị Bình', '0912345678', 'binh@gmail.com', '123456', 'CUSTOMER', 'Hồ Chí Minh'),

    ('Lê Minh Cường', '0923456789', 'cuong@gmail.com', '123456', 'CUSTOMER', 'Đà Nẵng')

INSERT INTO customer
(name, phone, email, password, role, address)
VALUES
    ('Admin', '000', 'admin@gmail.com', '123456', 'ADMIN', 'KG')
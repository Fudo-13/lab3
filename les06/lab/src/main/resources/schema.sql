CREATE TABLE CATEGORIES (
                            category_id INT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            description VARCHAR(255)
);

CREATE TABLE PRODUCTS (
                          product_id INT PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          description VARCHAR(255),
                          category_id INT NOT NULL,
                          price DECIMAL(10,2),
                          stock_quantity INT,
                          image_url VARCHAR(255),
                          created_at TIMESTAMP,
                          updated_at TIMESTAMP,

                          CONSTRAINT fk_products_categories
                              FOREIGN KEY (category_id)
                                  REFERENCES CATEGORIES(category_id)
);
package ru.bsuedu.cad.lab;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DataBaseRenderer implements Renderer {

    private final JdbcTemplate jdbcTemplate;
    private final ProductProvider productProvider;
    private final CategoryProvider categoryProvider;
    private final CategoryRequest categoryRequest;

    public DataBaseRenderer(
            JdbcTemplate jdbcTemplate,
            ProductProvider productProvider,
            CategoryProvider categoryProvider,
            CategoryRequest categoryRequest
    ) {
        this.jdbcTemplate = jdbcTemplate;
        this.productProvider = productProvider;
        this.categoryProvider = categoryProvider;
        this.categoryRequest = categoryRequest;
    }

    @Override
    public void render() {
        for (Category category : categoryProvider.getCategories()) {
            jdbcTemplate.update(
                    "INSERT INTO CATEGORIES(category_id, name, description) VALUES (?, ?, ?)",
                    category.getCategoryId(),
                    category.getName(),
                    category.getDescription()
            );
        }

        for (Product product : productProvider.getProducts()) {
            jdbcTemplate.update(
                    """
                    INSERT INTO PRODUCTS(product_id, name, description, category_id, price,
                    stock_quantity, image_url, created_at, updated_at)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """,
                    product.productId,
                    product.name,
                    product.description,
                    product.categoryId,
                    product.price,
                    product.stockQuantity,
                    product.imageUrl,
                    product.createdAt,
                    product.updatedAt
            );
        }

        categoryRequest.printCategoriesWithMoreThanOneProduct();
    }
}
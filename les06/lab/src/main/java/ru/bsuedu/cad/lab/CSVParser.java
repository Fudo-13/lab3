package ru.bsuedu.cad.lab;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Component
public class CSVParser implements Parser {

    @Override
    public List<Product> parse(String content) {

        List<Product> products = new ArrayList<>();

        String[] lines = content.split("\n");

        for (String line : lines) {

            String[] data = line.split(",");

            Product product = new Product();

            product.productId = Long.parseLong(data[0]);
            product.name = data[1];
            product.description = data[2];
            product.categoryId = Integer.parseInt(data[3]);
            product.price = new BigDecimal(data[4]);
            product.stockQuantity = Integer.parseInt(data[5]);
            product.imageUrl = data[6];

            products.add(product);
        }

        return products;
    }
}
package ru.bsuedu.cad.lab;
import org.springframework.stereotype.Component;
import java.util.List;
@Component
public class ConsoleTableRenderer implements Renderer {

    private ProductProvider provider;

    public ConsoleTableRenderer(ProductProvider provider) {
        this.provider = provider;
    }

    @Override
    public void render() {

        List<Product> products = provider.getProducts();

        System.out.println("ID | NAME | PRICE | STOCK");

        for (Product product : products) {

            System.out.println(
                    product.productId + " | " +
                            product.name + " | " +
                            product.price + " | " +
                            product.stockQuantity
            );
        }
    }
}
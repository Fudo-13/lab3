package ru.bsuedu.cad.lab;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;
import java.util.List;

@Component
public class HTMLTableRenderer implements Renderer {

    private final ProductProvider provider;

    public HTMLTableRenderer(ProductProvider provider) {
        this.provider = provider;
    }

    @Override
    public void render() {

        List<Product> products = provider.getProducts();

        try (PrintWriter writer =
                     new PrintWriter("products.html")) {

            writer.println("<html>");
            writer.println("<body>");
            writer.println("<table border='1'>");

            writer.println("""
                    <tr>
                        <th>ID</th>
                        <th>NAME</th>
                        <th>PRICE</th>
                        <th>STOCK</th>
                    </tr>
                    """);

            for (Product product : products) {

                writer.println("<tr>");

                writer.println("<td>" + product.productId + "</td>");
                writer.println("<td>" + product.name + "</td>");
                writer.println("<td>" + product.price + "</td>");
                writer.println("<td>" + product.stockQuantity + "</td>");

                writer.println("</tr>");
            }

            writer.println("</table>");
            writer.println("</body>");
            writer.println("</html>");

            System.out.println(
                    "products.html created"
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
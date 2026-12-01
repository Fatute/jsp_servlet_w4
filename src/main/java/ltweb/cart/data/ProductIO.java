package ltweb.cart.data;

import ltweb.cart.model.Product;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ProductIO {
    public static Product getProduct(String productCode, String filepath) throws IOException {
        if (productCode == null || filepath == null) return null;

        Path path = Paths.get(filepath);
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;

            String[] parts = trimmed.split("\\|");
            if (parts.length >= 3 && productCode.trim().equals(parts[0].trim())) {
                Product product = new Product();
                product.setCode(parts[0]);
                product.setDescription(parts[1]);
                product.setPrice(Double.parseDouble(parts[2]));
                return product;
            }
        }
        return null;
    }

    public static List<Product> getProducts(String productCode, String filepath) throws IOException {
        if (productCode == null || filepath == null) return null;

        Path path = Paths.get(filepath);
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Product> products = new ArrayList<>();

        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;

            String[] parts = trimmed.split("\\|");
            if (parts.length >= 3 && productCode.trim().equals(parts[0].trim())) {
                Product product = new Product();
                product.setCode(parts[0]);
                product.setDescription(parts[1]);
                product.setPrice(Double.parseDouble(parts[2]));
                products.add(product);
            }
        }
        return products;
    }

    public static List<Product> getAllProducts(String filepath) throws IOException {
        List<Product> products = new ArrayList<>();
        if (filepath == null) return products;

        Path path = Paths.get(filepath);
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;

            String[] parts = trimmed.split("\\|");
            if (parts.length >= 3) {
                Product product = new Product();
                product.setCode(parts[0].trim());
                product.setDescription(parts[1].trim());
                product.setPrice(Double.parseDouble(parts[2].trim()));
                products.add(product);
            }
        }
        return products;
    }
}

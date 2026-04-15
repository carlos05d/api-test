package meta_beta.demo;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();

    @PostConstruct
    public void init() {
        products.add(new Product(1L, "Laptop", "Informatique", 5000, 5));
        products.add(new Product(2L, "Souris", "Informatique", 100, 20));
        products.add(new Product(3L, "Chaise", "Mobilier", 800, 10));
        products.add(new Product(4L, "Table", "Mobilier", 1500, 2));
        products.add(new Product(5L, "Casque", "Informatique", 300, 15));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public List<Product> filterByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Product> filterByMaxPrice(double maxPrice) {
        return products.stream()
                .filter(p -> p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Product> filterByCategoryAndMaxPrice(String category, double maxPrice) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category) && p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Product> searchByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> filter(String category, Double maxPrice) {
        return products.stream()
                .filter(p -> category == null || p.getCategory().equalsIgnoreCase(category))
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Product> sort(String by) {
        List<Product> sorted = new ArrayList<>(products);
        if ("price".equalsIgnoreCase(by)) {
            sorted.sort(Comparator.comparingDouble(Product::getPrice));
        } else if ("name".equalsIgnoreCase(by)) {
            sorted.sort(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));
        }
        return sorted;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Product addProduct(Product product) {
        Long newId = products.stream()
                .mapToLong(Product::getId)
                .max()
                .orElse(0L) + 1;
        product.setId(newId);
        products.add(product);
        return product;
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = getProductById(id);
        if (product != null) {
            product.setName(updatedProduct.getName());
            product.setCategory(updatedProduct.getCategory());
            product.setPrice(updatedProduct.getPrice());
            product.setQuantity(updatedProduct.getQuantity());
        }
        return product;
    }

    public boolean deleteProduct(Long id) {
        Product product = getProductById(id);
        if (product != null) {
            products.remove(product);
            return true;
        }
        return false;
    }
}

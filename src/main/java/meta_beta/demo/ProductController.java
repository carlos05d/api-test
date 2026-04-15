package meta_beta.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // GET /api/products - Retourner tous les produits
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    // GET /api/products/{id} - Retourner un produit par ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = service.getProductById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }

    // POST /api/products - Ajouter un produit
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product created = service.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/products/{id} - Modifier un produit
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updated = service.updateProduct(id, product);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/products/{id} - Supprimer un produit
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = service.deleteProduct(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET /api/products/filter?category=Informatique&maxPrice=1000
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double maxPrice) {

        // Validation: maxPrice < 0 retourne 400 Bad Request
        if (maxPrice != null && maxPrice < 0) {
            return ResponseEntity.badRequest().build();
        }

        List<Product> result;
        if (category != null && maxPrice != null) {
            result = service.filterByCategoryAndMaxPrice(category, maxPrice);
        } else if (category != null) {
            result = service.filterByCategory(category);
        } else if (maxPrice != null) {
            result = service.filterByMaxPrice(maxPrice);
        } else {
            result = service.getAllProducts();
        }

        return ResponseEntity.ok(result);
    }

    // GET /api/products/search?name=lap
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false) String name) {

        if (name == null || name.isEmpty()) {
            return ResponseEntity.ok(service.getAllProducts());
        }

        List<Product> result = service.searchByName(name);
        return ResponseEntity.ok(result);
    }

    // GET /api/products/sort?by=price ou by=name
    @GetMapping("/sort")
    public ResponseEntity<List<Product>> sortProducts(
            @RequestParam(required = false) String by) {

        if (by == null || by.isEmpty()) {
            return ResponseEntity.ok(service.getAllProducts());
        }

        List<Product> result = service.sort(by);
        return ResponseEntity.ok(result);
    }
}

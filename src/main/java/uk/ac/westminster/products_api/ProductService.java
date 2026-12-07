package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }


    // Get all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Add a product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Find a product by ID
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Delete a product
    public void deleteProduct(Long id) {
        getProductById(id);
        repository.delete(id);
    }

    // Find products by name
    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    // Get summaries of all products
    public List<String> getAllSummaries() {

        List<String> summaries = new ArrayList<>();

        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }

        return summaries;
    }
}





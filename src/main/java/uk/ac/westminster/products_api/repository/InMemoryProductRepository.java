package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();

    private Long nextId = 1L;

    // Constructor: add the sample products
    public InMemoryProductRepository() {

        save(new DigitalProduct(
                null,
                "Clean Code (E-book)",
                29.99,
                "/downloads/clean-code.pdf",
                4.2
        ));

        save(new PhysicalProduct(
                null,
                "27-inch Monitor",
                249.99,
                5.4,
                "61cm x 41cm x 18cm"
        ));
    }

    // Return all products
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    // Find a product by ID
    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    // Find products by name
    @Override
    public List<Product> findByName(String name) {
        return store.values().stream()
                .filter(product -> product.getName().contains(name))
                .toList();
    }

    // Save a product
    @Override
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }

        store.put(product.getId(), product);

        return product;
    }

    // Delete a product
    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
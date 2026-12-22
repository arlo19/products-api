package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    // Returns all products
    List<Product> findAll();

    // Finds a product using its ID
    Optional<Product> findById(Long id);

    // Finds products by name
    List<Product> findByName(String name);

    // Saves a new product or updates an existing product
    Product save(Product product);

    // Deletes a product using its ID
    void delete(Long id);

}







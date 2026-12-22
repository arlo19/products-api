package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
public class ProductController {


    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Get all products
    @Operation(
            summary = "Get all products",
            description = "Returns all products available in the catalogue."
    )

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Find a product by ID
    @Operation(
            summary = "Get a product by ID",
            description = "Returns the product with the specified ID. Responds with 404 Not Found if no product exists with this ID."
    )

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Add a product
    @Operation(
            summary = "Add a new digital product",
            description = "Creates and returns a new digital product with HTTP 201 Created."
    )

    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody DigitalProduct product) {
        Product savedProduct = productService.addProduct(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedProduct);
    }
    // Delete a product
    @Operation(
            summary = "Delete a product by ID",
            description = "Deletes the product with the specified ID. Responds with 200 OK on success or 404 Not Found if the product does not exist."
    )

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    // Find products by name
    @Operation(
            summary = "Search products by name",
            description = "Returns products whose names contain the supplied search text."
    )

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    // Get summaries of all products
    @Operation(
            summary = "Get all product summaries",
            description = "Returns a list of text summaries for all products in the catalogue."
    )

    @GetMapping("/products/summaries")
    public List<String> getSummaries() { return productService.getAllSummaries();}

}

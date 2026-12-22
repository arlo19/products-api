package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.repository.InMemoryProductRepository;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;
import java.util.List;

class InMemoryProductRepositoryTest {
    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {

        // Create a new product without an ID
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1);

        // Save the product
        Product saved = repository.save(notes);

        // Check that an ID was assigned
        assertNotNull(saved.getId());

        // Check that the saved product can be found
        assertSame(notes, repository.findById(saved.getId()).get());
    }


    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {

        // Search for a product with an ID that does not exist
        Optional<Product> result = repository.findById(99L);

        // Check that no product was found
        assertTrue(result.isEmpty());
    }


    @Test
    void shouldDeleteProduct() {

        // Save a new product
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.save(notes);

        // Delete the saved product
        repository.delete(saved.getId());

        // Check that the product no longer exists
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void shouldFindProductsByName() {

        // Create and save a product
        Product notes = new DigitalProduct(
                null, "Java Programming Notes", 4.99, "/dl/3", 1.1);

        repository.save(notes);

        // Search using part of the product name
        List<Product> results = repository.findByName("Programming");

        // Check that the matching product is returned
        assertEquals(1, results.size());
        assertSame(notes, results.get(0));
    }

}

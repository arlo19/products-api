package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

class ProductServiceTest {
    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    @Test
    void shouldReturnAllProducts() {

        // Arrange
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        // Act
        List<Product> result = service.getAllProducts();

        // Assert
        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductById() {

        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        // Act
        Product result = service.getProductById(1L);

        // Assert
        assertEquals("E-book", result.getName());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(ProductNotFoundException.class,
                () -> service.getProductById(99L));
    }

    //activity3

    @Test
    void shouldSaveProduct() {

        // Arrange
        when(repository.save(ebook)).thenReturn(ebook);

        // Act
        Product result = service.addProduct(ebook);

        // Assert
        assertEquals("E-book", result.getName());
        verify(repository).save(ebook);
    }


    @Test
    void shouldDeleteExistingProduct() {

        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        // Act
        service.deleteProduct(1L);

        // Assert
        verify(repository).delete(1L);
    }


    @Test
    void shouldNotDeleteProductWhenNotFound() {

        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(ProductNotFoundException.class,
                () -> service.deleteProduct(99L));

        // Verify delete was never called
        verify(repository, never()).delete(any());
    }

    @Test
    void shouldFindProductsByName() {

        // Arrange
        when(repository.findByName("E-book")).thenReturn(List.of(ebook));

        // Act
        List<Product> result = service.findByName("E-book");

        // Assert
        assertEquals(1, result.size());
        assertEquals("E-book", result.get(0).getName());
        verify(repository).findByName("E-book");
    }



}

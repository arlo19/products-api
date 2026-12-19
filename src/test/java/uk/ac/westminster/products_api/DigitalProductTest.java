package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {
    @Test
    void shouldSetValidPrice() {
        // Arrange
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        // Act
        product.setPrice(15.99);

        // Assert
        assertEquals(15.99, product.getPrice());
    }

    @Test
    void shouldRejectNegativePrice() {
        // Arrange
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> product.setPrice(-5.00));
    }


    @Test
    void shouldApplyNormalDiscount() {
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        product.applyDiscount(0.10);

        assertEquals(8.991, product.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscount() {
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        product.applyDiscount(0);

        assertEquals(9.99, product.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptMaximumDiscount() {
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        product.applyDiscount(0.20);

        assertEquals(7.992, product.getDiscountedPrice(), 0.001);
    }


    @Test
    void shouldRejectNegativeDiscount() {
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveMaximum() {
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(0.21));
    }


    @Test
    void shouldNotChangeDiscountedPriceWhenDiscountIsInvalid() {
        DigitalProduct product =
                new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        product.applyDiscount(0.10);

        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(0.25));

        assertEquals(8.991, product.getDiscountedPrice(), 0.001);
    }

}

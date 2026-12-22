package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void shouldReturnAllProducts() throws Exception {

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/products")
                )
                .andExpect(
                        org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk()
                );
    }

    @Test
    void shouldReturnProductById() throws Exception {

        DigitalProduct product = new DigitalProduct(
                1L,
                "Java Programming E-book",
                35.99,
                "https://example.com/java",
                5.2
        );

        org.mockito.Mockito.when(productService.getProductById(1L))
                .thenReturn(product);

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/products/1")
                )
                .andExpect(
                        org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk()
                );
    }

    @Test
    void shouldReturn404WhenProductNotFound() throws Exception {

        org.mockito.Mockito.when(productService.getProductById(999L))
                .thenThrow(new ProductNotFoundException(999L));

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/products/999")
                )
                .andExpect(
                        org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isNotFound()
                );
    }

    @Test
    void shouldCreateProduct() throws Exception {

        DigitalProduct product = new DigitalProduct(
                3L,
                "Java Programming E-book",
                35.99,
                "https://example.com/java",
                5.2
        );

        org.mockito.Mockito.when(productService.addProduct(
                org.mockito.ArgumentMatchers.any(DigitalProduct.class)
        )).thenReturn(product);

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/products")
                                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "name": "Java Programming E-book",
                                "price": 35.99,
                                "downloadUrl": "https://example.com/java",
                                "fileSizeMB": 5.2
                            }
                            """)
                )
                .andExpect(
                        org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isCreated()
                );
    }

    @Test
    void shouldDeleteProduct() throws Exception {

        mockMvc.perform(
                        org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete("/products/1")
                )
                .andExpect(
                        org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk()
                );

        org.mockito.Mockito.verify(productService)
                .deleteProduct(1L);
    }
}

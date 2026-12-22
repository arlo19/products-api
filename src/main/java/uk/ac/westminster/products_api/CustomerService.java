package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;

@Service

public class CustomerService {
    public Customer getById(Long id) {

        Address address = new Address(
                "115 New Cavendish Street",
                "London",
                "W1W 6UW"
        );

        return new Customer(
                id,
                "Ada Lovelace",
                "ada@example.com",
                address
        );
    }
}

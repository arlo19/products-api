
# Testing Notes

The project uses JUnit 5 to test product price validation, discount calculations, repository operations, and application context loading.

Mockito is used in ProductServiceTest to mock the ProductRepository allowing the service layer to be tested independently without relying on the actual repository implementation.

The tests cover valid and invalid prices, discount boundaries, product retrieval, saving, deletion, missing product IDs and service-layer behavior, controller endpoint behavior and database persistence are not covered by these tests.

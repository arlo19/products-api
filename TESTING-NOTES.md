# Testing Notes

The project uses JUnit 5 to test product price validation, discount calculations, repository operations, service behaviour and application context loading.

Mockito is used in `ProductServiceTest` to mock the `ProductRepository`, allowing the service layer to be tested independently without relying on the actual repository implementation.

The tests cover valid and invalid prices, discount boundaries, product retrieval, saving, deletion, missing product IDs, product-name searching and service-layer behaviour. `ProductControllerTest` uses `@WebMvcTest` and MockMvc to test HTTP endpoint responses, including successful requests, product creation and handling missing products.

The project currently uses an in-memory repository. Therefore, database persistence and database integration are not covered by the tests.

The latest test run reported 25 tests with no failures or errors.
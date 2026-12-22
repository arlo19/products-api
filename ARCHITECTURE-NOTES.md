# Architecture rationale

## 1. Architecture

The Products API uses a three-layer architecture. `ProductController` handles HTTP requests and responses, `ProductService` manages application logic, and the repository layer handles data storage. The `ProductRepository` interface defines storage operations, while `InMemoryProductRepository` implements them. The `Product`, `DigitalProduct` and `PhysicalProduct` classes form the product model hierarchy.

## 2. Design quality

The architecture promotes low coupling because `ProductService` depends on the `ProductRepository` interface rather than directly on `InMemoryProductRepository`. Constructor-based Dependency Injection supplies this dependency. High cohesion is supported by separating HTTP handling, business operations and data access into classes with distinct responsibilities.

## 3. Evidence

The complete class diagram (ProductsClassDig) illustrates the class relationships and three layers. The POST `/products` sequence diagram shows the interaction between `ProductController`, `ProductService` and `ProductRepository`. Further evidence includes `ProductServiceTest`, which uses a Mockito mock to test service behaviour, the Swagger documentation screenshots, and the layer audit completed in Tutorial 9.

## 4. Trade-off

`InMemoryProductRepository` uses a `HashMap` to store products, keeping the implementation simple without requiring database configuration. However, data is lost when the application restarts, and storage is not shared between application instances. Replacing it with a database-backed implementation would require database configuration and a new class implementing `ProductRepository`, while `ProductService` could retain its existing interface dependency.

## 5. Sustainability and Ethics

### Sustainability

The three-layer architecture improves maintainability by separating HTTP handling, application logic and data access. The `ProductRepository` interface also supports reusability because another storage implementation can replace `InMemoryProductRepository` without requiring changes to the service layer. For efficiency, retrieving an individual product should use `findById()` rather than loading all products and filtering them. This reduces unnecessary processing as the product catalogue grows.

### Ethics

Privacy should be considered when handling customer information, ensuring that only necessary personal data is collected and stored. The API supports accessibility for its consumers through documented endpoints and meaningful HTTP responses. Input validation should also avoid unnecessarily restrictive assumptions that could exclude legitimate users. Finally, responsibility for the correctness, security and quality of submitted code remains with the developer, including when AI tools are used.

 
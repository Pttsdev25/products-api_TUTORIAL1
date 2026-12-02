# Design Notes – Tutorial 7

1.Modularity: I applied the Dependency Inversion Principle: `ProductService.java` depends only on the `ProductRepository` interface (`repository/ProductRepository.java`), and all storage code lives in `repository/InMemoryProductRepository.java`, so business rules and storage are in separate classes.

2.Testability: `ProductController` and `ProductService` now receive their dependencies through constructors into `final` fields instead of `@Autowired` fields, so a test can create `new ProductService(fakeRepository)` with a fake repository — impossible before, when the service built its own `ArrayList`.

3.Swap test: Moving to a database would only need a new class such as `JdbcProductRepository implements ProductRepository`; `ProductService` and `ProductController` would need zero changes because they never mention the concrete class.

# Design Notes

**Modularity:** I applied the Dependency Inversion principle in `ProductService.java`, which depends on the `ProductRepository` interface through its constructor instead of on `InMemoryProductRepository`, so business rules are separated from storage.

**Testability:** Because `ProductService` receives its repository through the constructor, I can now write a unit test that creates it with `new ProductService(fakeRepository)` and passes in a fake repository, which was impossible when the product list was stored inside the service.

**The swap test:** If I moved to a database, I would only add a new class implementing `ProductRepository` (as I tested with `JdbcProductRepository`), and `ProductService.java` and `ProductController.java` would not change, because they only know the interface.


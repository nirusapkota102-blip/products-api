# Design Notes

**Modularity:** In `ProductService.java`, I made the service depend on the `ProductRepository` interface instead of `InMemoryProductRepository`, so the business rules are kept separate from the storage.

**Testability:** Because `ProductService` gets its repository through the constructor, I can write a test that creates it with `new ProductService(fakeRepository)`, which was not possible when the product list was stored inside the service.

**The swap test:** If I moved to a database, I would only add a new class that implements `ProductRepository`, and `ProductService.java` and `ProductController.java` would not change, because they only know about the interface.


package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    // Stores products using their ID as the key
    private final Map<Long, Product> store = new HashMap<>();

    // Automatically generates product IDs
    private Long nextId = 1L;

    // Save a product
    @Override
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }

        store.put(product.getId(), product);

        return product;
    }

    // Return all products
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    // Find a product using its ID
    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    // Delete a product using its ID
    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    // Add the starting products
    public InMemoryProductRepository() {

        DigitalProduct ebook = new DigitalProduct(
                null,
                "Java E-book",
                19.99,
                50.0,
                "https://example.com/java-ebook"
        );

        ebook.applyDiscount(0.10);
        save(ebook);

        PhysicalProduct laptop = new PhysicalProduct(
                null,
                "Laptop",
                999.99,
                2.5,
                "35 x 25 x 2 cm"
        );

        laptop.applyDiscount(0.10);
        save(laptop);
    }
}



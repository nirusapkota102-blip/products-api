package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;

import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import java.util.List;

@Service
public class ProductService {

    // The interface, never the implementation
    private final ProductRepository repository;

    // Constructor
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Add a new product
    public Product addProduct(Product product) {

        if (product instanceof Discountable d) {
            d.applyDiscount(0.10);
        }

        return repository.save(product);
    }

    // Get one product using its ID
    public Product getProductById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Delete a product using its ID
    public void deleteProduct(Long id) {

        if (repository.findById(id).isEmpty()) {
            throw new ProductNotFoundException(id);
        }

        repository.delete(id);
    }

    // Search products by name
    public List<Product> findByName(String name) {

        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    // Get summaries of all products
    public List<String> getAllSummaries() {

        return repository.findAll().stream()
                .map(Product::getSummary)
                .toList();
    }
}










package uk.ac.westminster.products_api.exception;

// Custom unchecked exception for products that cannot be found
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}


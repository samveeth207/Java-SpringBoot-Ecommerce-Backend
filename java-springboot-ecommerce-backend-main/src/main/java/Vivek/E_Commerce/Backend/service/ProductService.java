package Vivek.E_Commerce.Backend.service;

import Vivek.E_Commerce.Backend.exception.ProductNotFoundException;
import Vivek.E_Commerce.Backend.model.Product;
import Vivek.E_Commerce.Backend.repository.ProductRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(int id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id
                        ));
    }

    public Product addProduct(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    public Product updateProduct(int id, Product updatedProduct) {

        Product existingProduct = getProductById(id);

        existingProduct.setTitle(updatedProduct.getTitle());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setImage(updatedProduct.getImage());
        existingProduct.setRating(updatedProduct.getRating());

        return productRepository.save(existingProduct);
    }

    public void deleteProduct(int id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    public List<Product> searchByTitle(String title) {
        return productRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Product> searchByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    public List<Product> searchByPrice(double price) {
        return productRepository.findByPrice(price);
    }

    public List<Product> searchByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public Page<Product> getProductsPage(
            int page, int size, String sortBy, String direction) {

        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return productRepository.findAll(pageable);
    }
}
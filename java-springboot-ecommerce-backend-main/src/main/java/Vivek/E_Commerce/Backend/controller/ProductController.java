package Vivek.E_Commerce.Backend.controller;

import Vivek.E_Commerce.Backend.model.Product;
import Vivek.E_Commerce.Backend.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public Product addProduct(@Valid @RequestBody Product product) {
        return productService.addProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable int id,
            @Valid @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return "Product deleted successfully with id: " + id;
    }

    @GetMapping("/search/title")
    public List<Product> searchByTitle(@RequestParam String title) {
        return productService.searchByTitle(title);
    }

    @GetMapping("/search/category")
    public List<Product> searchByCategory(@RequestParam String category) {
        return productService.searchByCategory(category);
    }

    @GetMapping("/search/price")
    public List<Product> searchByPrice(@RequestParam double price) {
        return productService.searchByPrice(price);
    }

    @GetMapping("/search/price-range")
    public List<Product> searchByPriceRange(
            @RequestParam double minPrice,
            @RequestParam double maxPrice) {

        return productService.searchByPriceRange(minPrice, maxPrice);
    }

    @GetMapping("/page")
    public Page<Product> getProductsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return productService.getProductsPage(page, size, sortBy, direction);
    }
}
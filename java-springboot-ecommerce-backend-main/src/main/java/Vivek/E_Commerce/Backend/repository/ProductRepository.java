package Vivek.E_Commerce.Backend.repository;

import Vivek.E_Commerce.Backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByTitleContainingIgnoreCase(String title);

    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findByPrice(double price);

    List<Product> findByPriceBetween(double minPrice, double maxPrice);
}
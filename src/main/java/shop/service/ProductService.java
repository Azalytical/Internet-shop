package shop.service;

import shop.domain.Product;
import shop.repository.ProductRepository;

import java.util.List;

/**
 * Сервис управления товарами.
 * SRP: отвечает только за бизнес-логику товаров.
 * DIP: зависит от интерфейса ProductRepository.
 */
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(Product product) {
        productRepository.add(product);
    }

    public Product getProductById(int id) {
        return productRepository.findById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByName(name);
    }

    public void updateProduct(Product product) {
        productRepository.update(product);
    }

    public void deleteProduct(int id) {
        productRepository.delete(id);
    }
}

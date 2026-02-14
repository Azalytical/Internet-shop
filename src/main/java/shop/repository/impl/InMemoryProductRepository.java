package shop.repository.impl;

import shop.domain.Product;
import shop.exception.EntityNotFoundException;
import shop.repository.ProductRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory реализация репозитория товаров.
 * Данные хранятся в Map (коллекция Java).
 */
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Integer, Product> storage = new LinkedHashMap<>();

    @Override
    public void add(Product product) {
        storage.put(product.getId(), product);
    }

    @Override
    public Product findById(Integer id) {
        Product product = storage.get(id);
        if (product == null) {
            throw new EntityNotFoundException("Товар с id=" + id + " не найден");
        }
        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Product product) {
        if (!storage.containsKey(product.getId())) {
            throw new EntityNotFoundException("Товар с id=" + product.getId() + " не найден");
        }
        storage.put(product.getId(), product);
    }

    @Override
    public void delete(Integer id) {
        if (!storage.containsKey(id)) {
            throw new EntityNotFoundException("Товар с id=" + id + " не найден");
        }
        storage.remove(id);
    }

    @Override
    public List<Product> findByName(String name) {
        List<Product> result = new ArrayList<>();
        for (Product product : storage.values()) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(product);
            }
        }
        return result;
    }
}

package shop.repository;

import shop.domain.Product;

import java.util.List;

/**
 * Интерфейс репозитория товаров.
 * ISP: специализированный интерфейс для работы с товарами.
 */
public interface ProductRepository extends CrudRepository<Product, Integer> {

    List<Product> findByName(String name);
}

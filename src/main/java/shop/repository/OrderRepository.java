package shop.repository;

import shop.domain.Order;

import java.util.List;

/**
 * Интерфейс репозитория заказов.
 */
public interface OrderRepository extends CrudRepository<Order, Integer> {

    List<Order> findByCustomerId(int customerId);
}

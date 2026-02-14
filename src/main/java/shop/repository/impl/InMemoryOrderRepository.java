package shop.repository.impl;

import shop.domain.Order;
import shop.exception.EntityNotFoundException;
import shop.repository.OrderRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory реализация репозитория заказов.
 */
public class InMemoryOrderRepository implements OrderRepository {

    private final Map<Integer, Order> storage = new LinkedHashMap<>();

    @Override
    public void add(Order order) {
        storage.put(order.getId(), order);
    }

    @Override
    public Order findById(Integer id) {
        Order order = storage.get(id);
        if (order == null) {
            throw new EntityNotFoundException("Заказ с id=" + id + " не найден");
        }
        return order;
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Order order) {
        if (!storage.containsKey(order.getId())) {
            throw new EntityNotFoundException("Заказ с id=" + order.getId() + " не найден");
        }
        storage.put(order.getId(), order);
    }

    @Override
    public void delete(Integer id) {
        if (!storage.containsKey(id)) {
            throw new EntityNotFoundException("Заказ с id=" + id + " не найден");
        }
        storage.remove(id);
    }

    @Override
    public List<Order> findByCustomerId(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order order : storage.values()) {
            if (order.getCustomerId() == customerId) {
                result.add(order);
            }
        }
        return result;
    }
}

package shop.repository.impl;

import shop.domain.Customer;
import shop.exception.EntityNotFoundException;
import shop.repository.CustomerRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory реализация репозитория покупателей.
 */
public class InMemoryCustomerRepository implements CustomerRepository {

    private final Map<Integer, Customer> storage = new LinkedHashMap<>();

    @Override
    public void add(Customer customer) {
        storage.put(customer.getId(), customer);
    }

    @Override
    public Customer findById(Integer id) {
        Customer customer = storage.get(id);
        if (customer == null) {
            throw new EntityNotFoundException("Покупатель с id=" + id + " не найден");
        }
        return customer;
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Customer customer) {
        if (!storage.containsKey(customer.getId())) {
            throw new EntityNotFoundException("Покупатель с id=" + customer.getId() + " не найден");
        }
        storage.put(customer.getId(), customer);
    }

    @Override
    public void delete(Integer id) {
        if (!storage.containsKey(id)) {
            throw new EntityNotFoundException("Покупатель с id=" + id + " не найден");
        }
        storage.remove(id);
    }

    @Override
    public Customer findByEmail(String email) {
        for (Customer customer : storage.values()) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                return customer;
            }
        }
        return null;
    }
}

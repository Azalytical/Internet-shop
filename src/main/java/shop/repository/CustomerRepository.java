package shop.repository;

import shop.domain.Customer;

/**
 * Интерфейс репозитория покупателей.
 */
public interface CustomerRepository extends CrudRepository<Customer, Integer> {

    Customer findByEmail(String email);
}

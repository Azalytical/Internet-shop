package shop.service;

import shop.domain.Customer;
import shop.repository.CustomerRepository;

import java.util.List;

/**
 * Сервис управления покупателями.
 * SRP: отвечает только за бизнес-логику покупателей.
 * DIP: зависит от интерфейса CustomerRepository.
 */
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void registerCustomer(Customer customer) {
        customerRepository.add(customer);
    }

    public Customer getCustomerById(int id) {
        return customerRepository.findById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public void updateCustomer(Customer customer) {
        customerRepository.update(customer);
    }

    public void deleteCustomer(int id) {
        customerRepository.delete(id);
    }

    public Customer findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
}

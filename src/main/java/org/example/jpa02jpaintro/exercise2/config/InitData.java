package org.example.jpa02jpaintro.exercise2.config;

import org.example.jpa02jpaintro.exercise1.model.Customer;
import org.example.jpa02jpaintro.exercise1.repository.CustomerRepository;
import org.example.jpa02jpaintro.exercise2.model.Order;
import org.example.jpa02jpaintro.exercise2.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component ("initDataexercise2")
public class InitData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public InitData(CustomerRepository customerRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public void run(String... args) {

        Customer customer1 = new Customer("MO Oman", "mo@example.com", "12345678");
        Customer customer2 = new Customer("Diddy D", "Diddy@example.com", "23456789");
        Customer customer3 = new Customer("Dudas Dendudu", "dudas@example.com", "34567890");

        customerRepository.save(customer1);
        customerRepository.save(customer2);
        customerRepository.save(customer3);

        System.out.println("Customers created: " + customerRepository.count());

        Order order1 = new Order("2", LocalDate.of(2024, 1, 15), 1.0, customer1);
        Order order2 = new Order("3", LocalDate.of(2024, 1, 16), 2.0, customer2);
        Order order3 = new Order("4", LocalDate.of(2024, 1, 17), 3.0, customer3);
        Order order4 = new Order("5", LocalDate.of(2024, 1, 18), 44.0, customer1);
        Order order5 = new Order("6", LocalDate.of(2024, 1, 19), 66.0, customer2);

        orderRepository.save(order1);
        orderRepository.save(order2);
        orderRepository.save(order3);
        orderRepository.save(order4);
        orderRepository.save(order5);

        System.out.println("Orders created: " + orderRepository.count());
    }
}


// Create and save customers FIRST
// (same as before)
// Add 5 Orders

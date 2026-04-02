package com.project.consumer.service;

import com.project.consumer.entity.Customer;
import com.project.consumer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;


    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(long id) {
        return customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer with id " + id + " not found"));
    }

    public Customer updateCustomer(Long id, Customer customer) {

        Customer currentCustomer = customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer with id " + id + " not found"));
        currentCustomer.setCustomerName(customer.getCustomerName());
        currentCustomer.setEmail(customer.getEmail());
        currentCustomer.setPhone(customer.getPhone());
        currentCustomer.setAddress(customer.getAddress());
        return customerRepository.save(currentCustomer);
    }

    public void deleteCustomer(long id) {
        if(!customerRepository.existsById(id)){
            throw new RuntimeException("Customer Not Found");
        }
        customerRepository.deleteById(id);
        System.out.println("Deleted Customer with id " + id);
    }


}

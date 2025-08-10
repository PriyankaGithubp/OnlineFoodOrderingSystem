package com.EY.OnlineFoodOrdering_System.service.impl;

import org.springframework.stereotype.Service;

import com.EY.OnlineFoodOrdering_System.pojo.Customer;
import com.EY.OnlineFoodOrdering_System.repo.CustomerRepository;
import com.EY.OnlineFoodOrdering_System.service.CustomerService;
import com.EY.OnlineFoodOrdering_System.pojo.Customer;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Override
    public Customer create(Customer customer) { return customerRepository.save(customer); }
    @Override
    public Customer getById(Long id) { return customerRepository.findById(id).orElse(null); }
    @Override
    public List<Customer> getAll() { return customerRepository.findAll(); }
//	@Override
//	public Customer create(Customer customer) {
//		// TODO Auto-generated method stub
//		return null;
//	}
}


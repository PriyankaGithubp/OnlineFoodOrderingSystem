package com.EY.OnlineFoodOrdering_System.service;

	import java.util.List;

import com.EY.OnlineFoodOrdering_System.pojo.Customer;

	public interface CustomerService {
	    Customer create(Customer customer);
	    Customer getById(Long id);
	    List<Customer> getAll();
	}

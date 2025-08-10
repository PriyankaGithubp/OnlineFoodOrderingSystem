package com.EY.OnlineFoodOrdering_System.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.EY.OnlineFoodOrdering_System.pojo.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> { }


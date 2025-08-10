package com.EY.OnlineFoodOrdering_System.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.EY.OnlineFoodOrdering_System.pojo.FoodOrder;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> { }


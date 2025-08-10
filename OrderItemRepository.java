package com.EY.OnlineFoodOrdering_System.repo;

	import org.springframework.data.jpa.repository.JpaRepository;

import com.EY.OnlineFoodOrdering_System.pojo.OrderItem;

	public interface OrderItemRepository extends JpaRepository<OrderItem, Long> { }



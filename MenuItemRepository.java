package com.EY.OnlineFoodOrdering_System.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.EY.OnlineFoodOrdering_System.pojo.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> { }


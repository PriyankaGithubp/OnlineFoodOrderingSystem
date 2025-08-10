package com.EY.OnlineFoodOrdering_System.service;


import java.util.List;

import com.EY.OnlineFoodOrdering_System.pojo.MenuItem;

public interface MenuItemService {
    MenuItem create(MenuItem menuItem);
    MenuItem getById(Long id);
    List<MenuItem> getAll();
}

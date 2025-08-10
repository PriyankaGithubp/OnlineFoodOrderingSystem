package com.EY.OnlineFoodOrdering_System.service.impl;

import org.springframework.stereotype.Service;

import com.EY.OnlineFoodOrdering_System.pojo.MenuItem;
import com.EY.OnlineFoodOrdering_System.repo.MenuItemRepository;
import com.EY.OnlineFoodOrdering_System.service.MenuItemService;

import java.util.List;

@Service
public class MenuItemServiceImpl implements MenuItemService {
    private final MenuItemRepository menuItemRepository;
    public MenuItemServiceImpl(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }
    @Override
    public MenuItem create(MenuItem menuItem) { return menuItemRepository.save(menuItem); }
    @Override
    public MenuItem getById(Long id) { return menuItemRepository.findById(id).orElse(null); }
    @Override
    public List<MenuItem> getAll() { return menuItemRepository.findAll(); }
//	@Override
//	public MenuItem create(MenuItem menuItem) {
//		// TODO Auto-generated method stub
//		return null;
//	}
}

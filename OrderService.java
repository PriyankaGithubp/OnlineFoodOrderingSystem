package com.EY.OnlineFoodOrdering_System.service;


import java.util.List;
import java.util.Map;

import com.EY.OnlineFoodOrdering_System.pojo.FoodOrder;
import com.EY.OnlineFoodOrdering_System.pojo.OrderStatus;

public interface OrderService {
    FoodOrder placeOrder(Long customerId, Map<Long, Integer> menuItemIdToQty);
    FoodOrder getOrder(Long orderId);
    FoodOrder updateStatus(Long orderId, OrderStatus status);
    void cancelOrder(Long orderId);
    List<FoodOrder> getAllOrders();
}


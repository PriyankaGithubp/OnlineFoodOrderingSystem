package com.EY.OnlineFoodOrdering_System.service.impl;



import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.EY.OnlineFoodOrdering_System.exception.ResourceNotFoundException;
import com.EY.OnlineFoodOrdering_System.pojo.Customer;
import com.EY.OnlineFoodOrdering_System.pojo.FoodOrder;
import com.EY.OnlineFoodOrdering_System.pojo.MenuItem;
import com.EY.OnlineFoodOrdering_System.pojo.OrderItem;
import com.EY.OnlineFoodOrdering_System.pojo.OrderStatus;
import com.EY.OnlineFoodOrdering_System.repo.CustomerRepository;
import com.EY.OnlineFoodOrdering_System.repo.FoodOrderRepository;
import com.EY.OnlineFoodOrdering_System.repo.MenuItemRepository;
import com.EY.OnlineFoodOrdering_System.repo.OrderItemRepository;
import com.EY.OnlineFoodOrdering_System.service.OrderService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {
    private final FoodOrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CustomerRepository customerRepository;
    private final MenuItemRepository menuItemRepository;

    public OrderServiceImpl(FoodOrderRepository orderRepository,
                            OrderItemRepository orderItemRepository,
                            CustomerRepository customerRepository,
                            MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.customerRepository = customerRepository;
        this.menuItemRepository = menuItemRepository;
    }

    @Override
    @Transactional
    public FoodOrder placeOrder(Long customerId, Map<Long, Integer> menuItemIdToQty) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        FoodOrder order = new FoodOrder();
        order.setCustomer(customer);

        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> e : menuItemIdToQty.entrySet()) {
            Long menuItemId = e.getKey();
            Integer qty = e.getValue();

            MenuItem menuItem = menuItemRepository.findById(menuItemId)
                    .orElseThrow(() -> new ResourceNotFoundException("Menu item not found: " + menuItemId));

            if (!menuItem.isAvailable()) {
                throw new IllegalArgumentException("Menu item not available: " + menuItem.getName());
            }

            OrderItem oi = new OrderItem();
            oi.setMenuItem(menuItem);
            oi.setQuantity(qty);
            oi.setPrice(menuItem.getPrice());
            oi.setOrder(order);
            order.getItems().add(oi);

            BigDecimal line = menuItem.getPrice().multiply(BigDecimal.valueOf(qty));
            total = total.add(line);
        }

        order.setTotal(total);

        FoodOrder saved = orderRepository.save(order);
        // Due to cascade, order items will be saved as well.
        return saved;
    }

    @Override
    public FoodOrder getOrder(Long orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    @Override
    public FoodOrder updateStatus(Long orderId, OrderStatus status) {
        FoodOrder order = getOrder(orderId);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Override
    public void cancelOrder(Long orderId) {
        FoodOrder order = getOrder(orderId);
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot cancel delivered order");
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    @Override
    public List<FoodOrder> getAllOrders() {
        return orderRepository.findAll();
    }

//	@Override
//	public FoodOrder updateStatus(Long orderId, OrderStatus status) {
//		// TODO Auto-generated method stub
//		return null;
//	}
}


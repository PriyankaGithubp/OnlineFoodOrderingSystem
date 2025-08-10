package com.EY.OnlineFoodOrdering_System.pojo;

	import jakarta.persistence.*;
	import java.math.BigDecimal;
	import java.time.LocalDateTime;
	import java.util.ArrayList;
	import java.util.List;

	@Entity
	@Table(name = "food_orders")
	public class FoodOrder {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private LocalDateTime placedAt = LocalDateTime.now();

	    @Enumerated(EnumType.STRING)
	    private OrderStatus status = OrderStatus.PLACED;

	    @ManyToOne
	    @JoinColumn(name = "customer_id")
	    private Customer customer;


	    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	    private List<OrderItem> items = new ArrayList<>();

	    @Column(precision = 10, scale = 2)
	    private BigDecimal total = BigDecimal.ZERO;

	    // constructors, getters, setters
	    public FoodOrder() {}
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public LocalDateTime getPlacedAt() { return placedAt; }
	    public void setPlacedAt(LocalDateTime placedAt) { this.placedAt = placedAt; }
	    public OrderStatus getStatus() { return status; }
	    public void setStatus(OrderStatus status) { this.status = status; }
	    public Customer getCustomer() { return customer; }
	    public void setCustomer(Customer customer) { this.customer = customer; }
	    public List<OrderItem> getItems() { return items; }
	    public void setItems(List<OrderItem> items) { this.items = items; }
	    public BigDecimal getTotal() { return total; }
	    public void setTotal(BigDecimal total) { this.total = total; }
	}




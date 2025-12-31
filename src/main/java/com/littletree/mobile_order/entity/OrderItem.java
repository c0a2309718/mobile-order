package com.littletree.mobile_order.entity;

import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Order order;

    private Long menuId;
    private String name;
    private int price;
    private int qty;

    public OrderItem() {}

    public OrderItem(Long menuId, String name, int price, int qty) {
        this.menuId = menuId;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public Long getId() { return id; }
    public Order getOrder() { return order; }
    public Long getMenuId() { return menuId; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getQty() { return qty; }

    public void setId(Long id) { this.id = id; }
    public void setOrder(Order order) { this.order = order; }
    public void setMenuId(Long menuId) { this.menuId = menuId; }
    public void setName(String name) { this.name = name; }
    public void setPrice(int price) { this.price = price; }
    public void setQty(int qty) { this.qty = qty; }
}

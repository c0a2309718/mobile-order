package com.littletree.mobile_order.controller;

import com.littletree.mobile_order.entity.Order;
import com.littletree.mobile_order.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminOrderController {

    private final OrderRepository orderRepo;

    public AdminOrderController(OrderRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    // 注文一覧
    @GetMapping("/orders")
    public String list(Model model) {
        List<Order> orders = orderRepo.findAll();
        // 新しい順に表示
        orders.sort(Comparator.comparing(Order::getCreatedAt).reversed());
        model.addAttribute("orders", orders);
        return "admin_orders";
    }

    // ステータス変更（NEW -> COOKING -> SERVED）
    @PostMapping("/orders/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        Order o = orderRepo.findById(id).orElseThrow();
        o.setStatus(status);
        orderRepo.save(o);
        return "redirect:/admin/orders";
    }
}

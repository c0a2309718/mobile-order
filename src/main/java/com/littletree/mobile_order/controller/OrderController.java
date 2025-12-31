package com.littletree.mobile_order.controller;

import com.littletree.mobile_order.entity.MenuItem;
import com.littletree.mobile_order.entity.Order;
import com.littletree.mobile_order.entity.OrderItem;
import com.littletree.mobile_order.repository.MenuItemRepository;
import com.littletree.mobile_order.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class OrderController {

    private final MenuItemRepository menuRepo;
    private final OrderRepository orderRepo;

    public OrderController(MenuItemRepository menuRepo, OrderRepository orderRepo) {
        this.menuRepo = menuRepo;
        this.orderRepo = orderRepo;
    }

    @GetMapping("/order")
    public String order(@RequestParam(defaultValue = "1") int table,
                        Model model) {
        model.addAttribute("table", table);
        model.addAttribute("menus", menuRepo.findAll());
        return "order";
    }

    @PostMapping("/order")
    public String submitOrder(@RequestParam int table,
                              @RequestParam(name = "qty") List<Integer> qtyList) {

        List<MenuItem> menus = menuRepo.findAll();

        Order order = new Order(table);

        for (int i = 0; i < menus.size(); i++) {
            int qty = qtyList.get(i);
            if (qty > 0) {
                MenuItem m = menus.get(i);
                // 注文時点の名前・価格をコピー
                order.addItem(new OrderItem(m.getId(), m.getName(), m.getPrice(), qty));
            }
        }

        // 何も選ばれてない場合は注文しないで戻す（簡易）
        if (order.getItems().isEmpty()) {
            return "redirect:/order?table=" + table;
        }

        orderRepo.save(order); // cascade で OrderItem も保存される
        return "redirect:/order/thanks?orderId=" + order.getId();
    }

    @GetMapping("/order/thanks")
    public String thanks(@RequestParam Long orderId, Model model) {
        model.addAttribute("orderId", orderId);
        return "thanks";
    }
}

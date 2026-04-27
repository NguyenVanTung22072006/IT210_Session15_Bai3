package com.example.it210_session15_bai3.controller;

import com.example.it210_session15_bai3.service.OrderService;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @GetMapping
    public String getOrders(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model
    ) {
        if (page < 0) {
            page = 0;
        }
        Page<Order> orderPage = orderService.getOrders(
                userId, page, size, status, sortBy, direction
        );
        if (page >= orderPage.getTotalPages() && orderPage.getTotalPages() > 0) {
            page = orderPage.getTotalPages() - 1;

            orderPage = orderService.getOrders(
                    userId, page, size, status, sortBy, direction
            );
        }
        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("totalItems", orderPage.getTotalElements());
        model.addAttribute("status", status);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "order-list";
    }
}
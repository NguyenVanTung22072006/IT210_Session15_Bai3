package com.example.it210_session15_bai3.service;

import com.example.it210_session15_bai3.Enum.OrderStatus;
import com.example.it210_session15_bai3.repository.OrderRepository;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    private final List<String> ALLOWED_SORT_FIELDS = List.of("createdAt", "totalAmount");
    public Page<Order> getOrders(
            Long userId,
            int page,
            int size,
            String status,
            String sortBy,
            String direction
    ) {
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "createdAt";
        }
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        if (status == null || status.equalsIgnoreCase("ALL")) {
            return orderRepository.findByUserId(userId, pageable);
        }
        try {
            return orderRepository.findByUserIdAndStatus(
                    userId,
                    OrderStatus.valueOf(status.toUpperCase()),
                    pageable
            );
        } catch (IllegalArgumentException e) {
            return orderRepository.findByUserId(userId, pageable);
        }
    }
}
package com.example.Bai7_letranbaokha.service;

import com.example.Bai7_letranbaokha.model.*;
import com.example.Bai7_letranbaokha.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class CartService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    private List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        return items.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
    }

    // SỬA: int -> Long
    public void addToCart(Long productId) {
        Product findProduct = productRepository.findById(productId).orElse(null);
        if (findProduct == null) return;

        items.stream()
                .filter(item -> item.getId().equals(findProduct.getId())) // Dùng .equals() cho Long
                .findFirst()
                .ifPresentOrElse(
                        item -> item.setQuantity(item.getQuantity() + 1),
                        () -> {
                            // Chú ý: Đảm bảo Constructor của CartItem cũng đã đổi tham số đầu tiên sang Long
                            CartItem newItem = new CartItem(findProduct.getId(), findProduct.getName(),
                                    findProduct.getPrice(), findProduct.getImage(), 1);
                            items.add(newItem);
                        }
                );
    }

    // SỬA: int -> Long
    public void updateQuantity(Long productId, int quantity) {
        items.stream()
                .filter(item -> item.getId().equals(productId))
                .findFirst()
                .ifPresent(item -> item.setQuantity(quantity));
    }

    // SỬA: int -> Long
    public void removeFromCart(Long productId) {
        items.removeIf(item -> item.getId().equals(productId));
    }

    public void clear() {
        items.clear();
    }

    @Transactional
    public Order checkout() {
        if (items.isEmpty()) return null;
        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(getTotal());
        order.setPaid(false);

        List<OrderDetail> details = items.stream().map(cartItem -> {
            OrderDetail detail = new OrderDetail();
            // cartItem.getId() giờ trả về Long, nên findById sẽ không lỗi nữa
            detail.setProduct(productRepository.findById(cartItem.getId()).orElse(null));
            detail.setPrice(cartItem.getPrice());
            detail.setQuantity(cartItem.getQuantity());
            detail.setOrder(order);
            return detail;
        }).toList();

        order.setOrderDetails(details);
        return orderRepository.save(order);
    }
}
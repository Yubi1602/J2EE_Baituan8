package com.example.Bai7_letranbaokha.controller;

import com.example.Bai7_letranbaokha.model.Order;
import com.example.Bai7_letranbaokha.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor // Tự động tạo Constructor để tiêm Service
public class CartController {

    private final CartService cartService;

    @GetMapping
    public String showCart(Model model) {
        model.addAttribute("cartItems", cartService.getItems());
        model.addAttribute("total", cartService.getTotal());
        return "cart/list";
    }

    // SỬA: int -> Long
    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable("id") Long id) {
        cartService.addToCart(id);
        return "redirect:/cart";
    }

    // SỬA: int productId -> Long productId
    @PostMapping("/update")
    public String updateQuantity(@RequestParam("productId") Long productId,
                                 @RequestParam("quantity") int quantity) {
        cartService.updateQuantity(productId, quantity);
        return "redirect:/cart";
    }

    // SỬA: int -> Long
    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") Long id) {
        cartService.removeFromCart(id);
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart() {
        cartService.clear();
        return "redirect:/cart";
    }

    @PostMapping("/order")
    public String checkout(RedirectAttributes redirectAttributes) {
        // Lấy hóa đơn vừa được tạo ra từ Service
        Order order = cartService.checkout();

        // Cực kỳ quan trọng: Thanh toán xong thì phải làm trống giỏ hàng
        cartService.clear();

        // Gửi hóa đơn này sang trang success
        redirectAttributes.addFlashAttribute("order", order);
        return "redirect:/cart/success";
    }

    @GetMapping("/success")
    public String checkoutSuccess() {
        // Giao diện sẽ tự động nhận được biến ${order} từ RedirectAttributes
        return "cart/success";
    }
}
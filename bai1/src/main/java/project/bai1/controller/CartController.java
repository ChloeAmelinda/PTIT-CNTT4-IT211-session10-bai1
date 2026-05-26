package project.bai1.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import project.bai1.enity.CartItem;
import project.bai1.service.CartService;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Slf4j
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {

        log.info("GET /api/cart/{}", userId);

        return cartService.getCartByUserId(userId);
    }

    @PostMapping("/add")
    public CartItem addToCart(@RequestBody CartItem cartItem) {
        log.info("Received add to cart request: userId={}, productId={}, quantity={}", cartItem.getUserId(), cartItem.getProductId(), cartItem.getQuantity());
        return cartService.addToCart(
                cartItem.getUserId(),
                cartItem.getProductId(),
                cartItem.getQuantity());
    }
}

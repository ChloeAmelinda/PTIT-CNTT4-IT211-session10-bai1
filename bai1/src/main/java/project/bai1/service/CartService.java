package project.bai1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import project.bai1.enity.CartItem;
import project.bai1.repository.CartItemRepository;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CartService {
    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }
    public CartItem addToCart(String userId, String productId, Integer quantity) {
        log.info("Adding to cart: userId={}, productId={}, quantity={}",
                userId, productId, quantity);

        Optional<CartItem> cartItemOpt = cartItemRepository.findByUserIdAndProductId(userId, productId);;

        CartItem cartItem;

        if (cartItemOpt.isPresent()) {
            cartItem = cartItemOpt.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            log.info("Updated existing cart item: {}", cartItem);
        } else {
            cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
            cartItem.setQuantity(quantity);
            log.info("Created new cart item: {}", cartItem);
        }

        return cartItemRepository.save(cartItem);
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Retrieving cart for userId={}", userId);
        return cartItemRepository.findByUserId(userId);
    }
}

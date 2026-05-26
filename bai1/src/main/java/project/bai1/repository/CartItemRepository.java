package project.bai1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai1.enity.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);

    List<CartItem> findByUserId(String userId);
}

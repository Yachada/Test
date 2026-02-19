// CartRepository.java
package com.eighti.training.backend.repository;
import com.eighti.training.backend.model.Cart;
import com.eighti.training.backend.model.CartItem;
import com.eighti.training.backend.model.DiningTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository
        extends JpaRepository<Cart, Long> {

    Optional<Cart> findByDiningTableAndCheckedOutFalse(
            DiningTable diningTable);
}


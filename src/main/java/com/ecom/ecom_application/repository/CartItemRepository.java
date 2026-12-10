package com.ecom.ecom_application.repository;

import com.ecom.ecom_application.model.CartItem;
import com.ecom.ecom_application.model.Product;
import com.ecom.ecom_application.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    CartItem findByUserAndProduct(User user, Product product);

    long deleteByUserAndProduct(User user, Product product);

    List<CartItem> findByUser(User user);

    long deleteByUser(User user);
}

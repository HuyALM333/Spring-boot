package com.example.My_projectDEMO.repository;

import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
   /** Trả về cart theo userId hoặc sessionId - ưu tiên userId */
   @Query("SELECT c FROM Cart c WHERE (c.userId = :userId AND :userId IS NOT NULL) OR (c.sessionId = :sessionId AND c.userId IS NULL)")
   Optional<Cart> findBySessionIdOrUserId(@Param("sessionId") String sessionId,
         @Param("userId") Long userId);

   Optional<Cart> findByUserId(Long userId);

   Optional<Cart> findBySessionId(String sessionId);
}

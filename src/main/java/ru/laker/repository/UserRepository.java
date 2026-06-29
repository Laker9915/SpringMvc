package ru.laker.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.laker.entity.User;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    Page<User> findAll(Pageable pageable);

    @Query("""
            SELECT u FROM User u
            LEFT JOIN FETCH u.orders
            WHERE u.userId = :id
            """)
    Optional<User> findByIdWithOrders(UUID id);
}

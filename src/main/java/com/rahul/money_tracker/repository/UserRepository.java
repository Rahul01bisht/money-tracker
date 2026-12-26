package com.rahul.money_tracker.repository;
import com.rahul.money_tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User,Long> {
 boolean existsByEmail(String email);
 Optional<User> findByEmailAndDeletedFalse(String email);
 Optional<User> findByIdAndDeletedFalse(Long id);
}

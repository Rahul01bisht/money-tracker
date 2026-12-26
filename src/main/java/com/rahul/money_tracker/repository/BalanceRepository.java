package com.rahul.money_tracker.repository;
import com.rahul.money_tracker.model.Balance;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.Optional;
public interface BalanceRepository extends JpaRepository<Balance,Long> {
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select b from Balance b where b.userId=:userId")
 Optional<Balance> findByUserIdForUpdate(@Param("userId") Long userId);
 Optional<Balance> findByUserId(Long userId);
}

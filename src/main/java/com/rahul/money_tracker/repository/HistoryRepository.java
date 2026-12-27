package com.rahul.money_tracker.repository;
import com.rahul.money_tracker.model.History;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HistoryRepository extends JpaRepository<History,Long> {
 List<History> findAllByUserIdOrderByTimeDescIdDesc(Long userId);
}

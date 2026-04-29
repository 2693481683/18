
package com.example.warehouse.repository;

import com.example.warehouse.entity.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    List<Reminder> findByUserId(Long userId);
    List<Reminder> findByUserIdAndStatus(Long userId, String status);
    List<Reminder> findByType(String type);
    int countByUserIdAndStatus(Long userId, String status);
}


package com.example.warehouse.repository;

import com.example.warehouse.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApprovalRepository extends JpaRepository<Approval, Long> {
    Optional<Approval> findByCode(String code);
    List<Approval> findByRequestUserId(Long requestUserId);
    List<Approval> findByStatus(String status);
    List<Approval> findByType(String type);
    boolean existsByCode(String code);
}

package org.example.onlinecalculator.repository;



import org.example.onlinecalculator.entity.CalculationHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CalculationHistoryRepository extends JpaRepository<CalculationHistory, Long> {

    List<CalculationHistory> findByOperator(String operator);

    Page<CalculationHistory> findAllByOrderByCreatedAtDesc(Pageable pageable);

    List<CalculationHistory> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    void deleteByCreatedAtBefore(LocalDateTime date);
}

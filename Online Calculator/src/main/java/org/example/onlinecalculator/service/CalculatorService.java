package org.example.onlinecalculator.service;




import org.example.onlinecalculator.dto.CalculationRequest;
import org.example.onlinecalculator.dto.CalculationResponse;
import org.example.onlinecalculator.entity.CalculationHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CalculatorService {

    CalculationResponse calculate(CalculationRequest request);

    List<CalculationHistory> getHistory();

    Page<CalculationHistory> getHistory(Pageable pageable);

    List<CalculationHistory> getHistoryByOperator(String operator);

    void clearHistory();

    CalculationHistory getCalculationById(Long id);
}
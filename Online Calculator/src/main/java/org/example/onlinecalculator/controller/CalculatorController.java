package org.example.onlinecalculator.controller;

import org.example.onlinecalculator.dto.CalculationRequest;
import org.example.onlinecalculator.dto.CalculationResponse;
import org.example.onlinecalculator.entity.CalculationHistory;
import org.example.onlinecalculator.service.CalculatorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "http://localhost:3000")
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    @PostMapping("/calculate")
    public ResponseEntity<CalculationResponse> calculate(@Valid @RequestBody CalculationRequest request) {
        CalculationResponse response = calculatorService.calculate(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    public ResponseEntity<List<CalculationHistory>> getHistory() {
        List<CalculationHistory> history = calculatorService.getHistory();
        return ResponseEntity.ok(history);
    }

    @GetMapping("/history/paged")
    public ResponseEntity<Page<CalculationHistory>> getHistoryPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<CalculationHistory> historyPage = calculatorService.getHistory(pageable);

        return ResponseEntity.ok(historyPage);
    }

    @GetMapping("/history/operator/{operator}")
    public ResponseEntity<List<CalculationHistory>> getHistoryByOperator(
            @PathVariable String operator) {

        List<CalculationHistory> history = calculatorService.getHistoryByOperator(operator);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/history/{id}")
    public ResponseEntity<CalculationHistory> getCalculationById(@PathVariable Long id) {
        CalculationHistory calculation = calculatorService.getCalculationById(id);
        return ResponseEntity.ok(calculation);
    }

    @DeleteMapping("/history/clear")
    public ResponseEntity<Void> clearHistory() {
        calculatorService.clearHistory();
        return ResponseEntity.noContent().build();
    }
}

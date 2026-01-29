package org.example.onlinecalculator.service.impl;





import org.example.onlinecalculator.dto.CalculationRequest;
import org.example.onlinecalculator.dto.CalculationResponse;
import org.example.onlinecalculator.entity.CalculationHistory;
import org.example.onlinecalculator.exception.CalculatorException;
import org.example.onlinecalculator.repository.CalculationHistoryRepository;
import org.example.onlinecalculator.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class    CalculatorServiceImpl implements CalculatorService {

    @Autowired
    private CalculationHistoryRepository calculationHistoryRepository;

    @Override
    public CalculationResponse calculate(CalculationRequest request) {
        Double operand1 = request.getOperand1();
        Double operand2 = request.getOperand2();
        String operator = request.getOperator();

        Double result;
        String expression;

        switch (operator) {
            case "+":
                result = operand1 + operand2;
                expression = operand1 + " + " + operand2 + " = " + result;
                break;

            case "-":
                result = operand1 - operand2;
                expression = operand1 + " - " + operand2 + " = " + result;
                break;

            case "*":
                result = operand1 * operand2;
                expression = operand1 + " * " + operand2 + " = " + result;
                break;

            case "/":
                if (operand2 == 0) {
                    throw new CalculatorException("Division by zero is not allowed");
                }
                result = operand1 / operand2;
                expression = operand1 + " / " + operand2 + " = " + result;
                break;

            case "^":
                result = Math.pow(operand1, operand2);
                expression = operand1 + " ^ " + operand2 + " = " + result;
                break;

            case "sqrt":
                if (operand1 < 0) {
                    throw new CalculatorException("Square root of negative numbers is not allowed");
                }
                result = Math.sqrt(operand1);
                expression = "sqrt(" + operand1 + ") = " + result;
                break;

            default:
                throw new CalculatorException("Invalid operator: " + operator);
        }

        // Save to history
        CalculationHistory history = new CalculationHistory();
        history.setOperand1(operand1);
        history.setOperand2(operand2);
        history.setOperator(operator);
        history.setResult(result);
        calculationHistoryRepository.save(history);

        // Prepare response
        CalculationResponse response = new CalculationResponse();
        response.setResult(result);
        response.setExpression(expression);
        response.setMessage("Calculation successful");

        return response;
    }

    @Override
    public List<CalculationHistory> getHistory() {
        return calculationHistoryRepository.findAll();
    }

    @Override
    public Page<CalculationHistory> getHistory(Pageable pageable) {
        return calculationHistoryRepository.findAllByOrderByCreatedAtDesc(pageable);
    }

    @Override
    public List<CalculationHistory> getHistoryByOperator(String operator) {
        return calculationHistoryRepository.findByOperator(operator);
    }

    @Override
    public void clearHistory() {
        // Delete records older than 30 days
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
        calculationHistoryRepository.deleteByCreatedAtBefore(thirtyDaysAgo);
    }

    @Override
    public CalculationHistory getCalculationById(Long id) {
        return calculationHistoryRepository.findById(id)
                .orElseThrow(() -> new CalculatorException("Calculation not found with id: " + id));
    }
}

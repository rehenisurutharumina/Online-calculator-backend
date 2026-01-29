package org.example.onlinecalculator.dto;



import java.time.LocalDateTime;

public class CalculationResponse {

    private Double result;
    private String expression;
    private LocalDateTime timestamp;
    private String message;

    // Constructors
    public CalculationResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public CalculationResponse(Double result, String expression) {
        this.result = result;
        this.expression = expression;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

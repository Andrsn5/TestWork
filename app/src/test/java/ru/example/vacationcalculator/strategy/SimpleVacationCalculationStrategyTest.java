package ru.example.vacationcalculator.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;
import ru.example.vacationcalculator.exception.ValidationException;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SimpleVacationCalculationStrategyTest {
    
    private SimpleVacationCalculationStrategy strategy;
    
    @BeforeEach
    void setUp() {
        strategy = new SimpleVacationCalculationStrategy();
    }
    
    @Test
    void calculate_WithValidParameters_ShouldReturnCorrectVacationPay() {
        BigDecimal averageSalary = new BigDecimal("600000");
        Integer vacationDays = 14;
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, vacationDays, null, null);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(vacationDays, response.getPayableDays());
        
        BigDecimal expectedDailySalary = averageSalary
                .divide(new BigDecimal("12"), 10, java.math.RoundingMode.HALF_UP)
                .divide(new BigDecimal("29.3"), 10, java.math.RoundingMode.HALF_UP);
        BigDecimal expectedVacationPay = expectedDailySalary.multiply(new BigDecimal(vacationDays))
                .setScale(2, java.math.RoundingMode.HALF_UP);
        
        assertEquals(expectedVacationPay, response.getVacationPay());
    }
    
    @Test
    void calculate_WithZeroSalary_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                BigDecimal.ZERO, 10, null, null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Average salary must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithNegativeSalary_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("-1000"), 10, null, null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Average salary must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithNullSalary_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                null, 10, null, null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Average salary must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithZeroVacationDays_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("100000"), 0, null, null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Vacation days must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithNegativeVacationDays_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("100000"), -5, null, null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Vacation days must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithNullVacationDays_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("100000"), null, null, null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Vacation days must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithSmallValues_ShouldReturnCorrectResult() {
        BigDecimal averageSalary = new BigDecimal("10000");
        Integer vacationDays = 1;
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, vacationDays, null, null);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(vacationDays, response.getPayableDays());
        assertTrue(response.getVacationPay().compareTo(BigDecimal.ZERO) > 0);
    }
}

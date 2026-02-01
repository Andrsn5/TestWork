package ru.example.vacationcalculator.strategy;

import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;
import ru.example.vacationcalculator.exception.ValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Simple vacation calculation strategy.
 * Used when vacation days are provided directly without date range.
 */
public class SimpleVacationCalculationStrategy implements VacationCalculationStrategy {
    
    private static final BigDecimal AVERAGE_DAYS_IN_MONTH = BigDecimal.valueOf(29.3);
    private static final BigDecimal MONTHS_IN_YEAR = BigDecimal.valueOf(12);
    
    @Override
    public VacationCalculationResponse calculate(VacationCalculationRequest request) {
        validateRequest(request);
        
        BigDecimal averageSalary = request.getAverageSalary();
        Integer vacationDays = request.getVacationDays();
        
        BigDecimal averageDailySalary = calculateAverageDailySalary(averageSalary);
        BigDecimal vacationPay = averageDailySalary.multiply(BigDecimal.valueOf(vacationDays));
        
        vacationPay = vacationPay.setScale(2, RoundingMode.HALF_UP);
        
        return new VacationCalculationResponse(vacationPay, vacationDays);
    }
    
    private void validateRequest(VacationCalculationRequest request) {
        if (request.getAverageSalary() == null || request.getAverageSalary().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Average salary must be positive");
        }
        
        if (request.getVacationDays() == null || request.getVacationDays() <= 0) {
            throw new ValidationException("Vacation days must be positive");
        }
    }
    
    private BigDecimal calculateAverageDailySalary(BigDecimal averageSalary) {
        return averageSalary
                .divide(MONTHS_IN_YEAR, 10, RoundingMode.HALF_UP)
                .divide(AVERAGE_DAYS_IN_MONTH, 10, RoundingMode.HALF_UP);
    }
}

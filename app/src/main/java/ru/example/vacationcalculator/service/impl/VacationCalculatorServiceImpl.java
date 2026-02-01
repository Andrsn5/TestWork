package ru.example.vacationcalculator.service.impl;

import org.springframework.stereotype.Service;
import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;
import ru.example.vacationcalculator.exception.ValidationException;
import ru.example.vacationcalculator.service.VacationCalculatorService;
import ru.example.vacationcalculator.strategy.CalendarAwareVacationCalculationStrategy;
import ru.example.vacationcalculator.strategy.SimpleVacationCalculationStrategy;
import ru.example.vacationcalculator.strategy.VacationCalculationStrategy;

/**
 * Implementation of VacationCalculatorService.
 * Manages strategy selection for vacation pay calculation.
 */
@Service
public class VacationCalculatorServiceImpl implements VacationCalculatorService {
    
    private final VacationCalculationStrategy simpleStrategy;
    private final VacationCalculationStrategy calendarAwareStrategy;
    
    public VacationCalculatorServiceImpl() {
        this.simpleStrategy = new SimpleVacationCalculationStrategy();
        this.calendarAwareStrategy = new CalendarAwareVacationCalculationStrategy();
    }
    
    @Override
    public VacationCalculationResponse calculateVacationPay(VacationCalculationRequest request) {
        validateRequest(request);
        
        VacationCalculationStrategy strategy = selectStrategy(request);
        return strategy.calculate(request);
    }
    
    private void validateRequest(VacationCalculationRequest request) {
        if (request.getAverageSalary() == null) {
            throw new ValidationException("Average salary is required");
        }
        
        if (!request.isDateBasedCalculation() && !request.isDaysBasedCalculation()) {
            throw new ValidationException("Either vacation days or date range (start and end dates) must be provided");
        }
        
        if (request.isDateBasedCalculation() && request.isDaysBasedCalculation()) {
            throw new ValidationException("Provide either vacation days or date range, not both");
        }
    }
    
    private VacationCalculationStrategy selectStrategy(VacationCalculationRequest request) {
        if (request.isDateBasedCalculation()) {
            return calendarAwareStrategy;
        } else {
            return simpleStrategy;
        }
    }
}

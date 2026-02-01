package ru.example.vacationcalculator.strategy;

import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;

/**
 * Strategy interface for vacation pay calculation.
 * Defines the contract for different vacation calculation algorithms.
 */
public interface VacationCalculationStrategy {
    
    /**
     * Calculates vacation pay based on the provided request.
     * 
     * @param request the vacation calculation request containing all necessary parameters
     * @return the calculation response with vacation pay amount and payable days
     */
    VacationCalculationResponse calculate(VacationCalculationRequest request);
}

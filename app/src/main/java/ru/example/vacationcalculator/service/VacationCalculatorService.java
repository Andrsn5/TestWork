package ru.example.vacationcalculator.service;

import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;

/**
 * Service interface for vacation pay calculation.
 * Defines the business logic contract for calculating vacation payments.
 */
public interface VacationCalculatorService {
    
    /**
     * Calculates vacation pay based on the provided request.
     * Automatically selects the appropriate calculation strategy based on input parameters.
     * 
     * @param request the vacation calculation request
     * @return the calculation response with vacation pay amount and payable days
     */
    VacationCalculationResponse calculateVacationPay(VacationCalculationRequest request);
}

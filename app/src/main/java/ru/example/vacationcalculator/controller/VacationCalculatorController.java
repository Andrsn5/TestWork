package ru.example.vacationcalculator.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;
import ru.example.vacationcalculator.service.VacationCalculatorService;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * REST controller for vacation pay calculation.
 * Provides the /calculate endpoint for vacation payment calculations.
 */
@RestController
@RequestMapping("/calculate")
public class VacationCalculatorController {
    
    private final VacationCalculatorService vacationCalculatorService;
    
    public VacationCalculatorController(VacationCalculatorService vacationCalculatorService) {
        this.vacationCalculatorService = vacationCalculatorService;
    }
    
    /**
     * Calculates vacation pay based on provided parameters.
     * 
     * @param averageSalary the average salary for the last 12 months (required)
     * @param vacationDays the number of vacation days (optional)
     * @param startDate the start date of vacation (optional, format: yyyy-MM-dd)
     * @param endDate the end date of vacation (optional, format: yyyy-MM-dd)
     * @return the calculation response with vacation pay amount and payable days
     */
    @GetMapping
    public ResponseEntity<VacationCalculationResponse> calculateVacationPay(
            @RequestParam BigDecimal averageSalary,
            @RequestParam(required = false) Integer vacationDays,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, vacationDays, startDate, endDate);
        
        VacationCalculationResponse response = vacationCalculatorService.calculateVacationPay(request);
        
        return ResponseEntity.ok(response);
    }
}

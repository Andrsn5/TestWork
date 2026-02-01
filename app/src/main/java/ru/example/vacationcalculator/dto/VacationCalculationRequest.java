package ru.example.vacationcalculator.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data Transfer Object for vacation calculation request.
 * Contains input parameters for calculating vacation pay.
 */
public class VacationCalculationRequest {
    
    private BigDecimal averageSalary;
    private Integer vacationDays;
    private LocalDate startDate;
    private LocalDate endDate;
    
    public VacationCalculationRequest() {
    }
    
    public VacationCalculationRequest(BigDecimal averageSalary, Integer vacationDays, 
                                    LocalDate startDate, LocalDate endDate) {
        this.averageSalary = averageSalary;
        this.vacationDays = vacationDays;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    
    public BigDecimal getAverageSalary() {
        return averageSalary;
    }
    
    public void setAverageSalary(BigDecimal averageSalary) {
        this.averageSalary = averageSalary;
    }
    
    public Integer getVacationDays() {
        return vacationDays;
    }
    
    public void setVacationDays(Integer vacationDays) {
        this.vacationDays = vacationDays;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    public LocalDate getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    
    public boolean isDateBasedCalculation() {
        return startDate != null && endDate != null;
    }
    
    public boolean isDaysBasedCalculation() {
        return vacationDays != null;
    }
}

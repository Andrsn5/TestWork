package ru.example.vacationcalculator.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object for vacation calculation response.
 * Contains the result of vacation pay calculation.
 */
public class VacationCalculationResponse {
    
    private BigDecimal vacationPay;
    private Integer payableDays;
    
    public VacationCalculationResponse() {
    }
    
    public VacationCalculationResponse(BigDecimal vacationPay, Integer payableDays) {
        this.vacationPay = vacationPay;
        this.payableDays = payableDays;
    }
    
    public BigDecimal getVacationPay() {
        return vacationPay;
    }
    
    public void setVacationPay(BigDecimal vacationPay) {
        this.vacationPay = vacationPay;
    }
    
    public Integer getPayableDays() {
        return payableDays;
    }
    
    public void setPayableDays(Integer payableDays) {
        this.payableDays = payableDays;
    }
}

package ru.example.vacationcalculator.strategy;

import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;
import ru.example.vacationcalculator.exception.ValidationException;
import ru.example.vacationcalculator.util.HolidayCalendar;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Calendar-aware vacation calculation strategy.
 * Used when start and end dates are provided, excluding weekends and holidays.
 */
public class CalendarAwareVacationCalculationStrategy implements VacationCalculationStrategy {
    
    private static final BigDecimal AVERAGE_DAYS_IN_MONTH = BigDecimal.valueOf(29.3);
    private static final BigDecimal MONTHS_IN_YEAR = BigDecimal.valueOf(12);
    
    @Override
    public VacationCalculationResponse calculate(VacationCalculationRequest request) {
        validateRequest(request);
        
        BigDecimal averageSalary = request.getAverageSalary();
        LocalDate startDate = request.getStartDate();
        LocalDate endDate = request.getEndDate();
        
        int payableDays = calculatePayableDays(startDate, endDate);
        BigDecimal averageDailySalary = calculateAverageDailySalary(averageSalary);
        BigDecimal vacationPay = averageDailySalary.multiply(BigDecimal.valueOf(payableDays));
        
        vacationPay = vacationPay.setScale(2, RoundingMode.HALF_UP);
        
        return new VacationCalculationResponse(vacationPay, payableDays);
    }
    
    private void validateRequest(VacationCalculationRequest request) {
        if (request.getAverageSalary() == null || request.getAverageSalary().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Average salary must be positive");
        }
        
        if (request.getStartDate() == null || request.getEndDate() == null) {
            throw new ValidationException("Start date and end date must be provided");
        }
        
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new ValidationException("Start date must be before or equal to end date");
        }
    }
    
    private int calculatePayableDays(LocalDate startDate, LocalDate endDate) {
        int payableDays = 0;
        LocalDate currentDate = startDate;
        
        while (!currentDate.isAfter(endDate)) {
            if (!HolidayCalendar.isNonWorkingDay(currentDate)) {
                payableDays++;
            }
            currentDate = currentDate.plusDays(1);
        }
        
        return payableDays;
    }
    
    private BigDecimal calculateAverageDailySalary(BigDecimal averageSalary) {
        return averageSalary
                .divide(MONTHS_IN_YEAR, 10, RoundingMode.HALF_UP)
                .divide(AVERAGE_DAYS_IN_MONTH, 10, RoundingMode.HALF_UP);
    }
}

package ru.example.vacationcalculator.strategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.example.vacationcalculator.dto.VacationCalculationRequest;
import ru.example.vacationcalculator.dto.VacationCalculationResponse;
import ru.example.vacationcalculator.exception.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;

import static org.junit.jupiter.api.Assertions.*;

class CalendarAwareVacationCalculationStrategyTest {
    
    private CalendarAwareVacationCalculationStrategy strategy;
    
    @BeforeEach
    void setUp() {
        strategy = new CalendarAwareVacationCalculationStrategy();
    }
    
    @Test
    void calculate_WithWorkingDaysOnly_ShouldReturnCorrectVacationPay() {
        BigDecimal averageSalary = new BigDecimal("600000");
        LocalDate startDate = LocalDate.of(2024, Month.MARCH, 4); // Monday
        LocalDate endDate = LocalDate.of(2024, Month.MARCH, 7); // Thursday
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, null, startDate, endDate);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(4, response.getPayableDays()); // 4 working days
        
        BigDecimal expectedDailySalary = averageSalary
                .divide(new BigDecimal("12"), 10, java.math.RoundingMode.HALF_UP)
                .divide(new BigDecimal("29.3"), 10, java.math.RoundingMode.HALF_UP);
        BigDecimal expectedVacationPay = expectedDailySalary.multiply(new BigDecimal(4))
                .setScale(2, java.math.RoundingMode.HALF_UP);
        
        assertEquals(expectedVacationPay, response.getVacationPay());
    }
    
    @Test
    void calculate_WithWeekendDays_ShouldExcludeWeekends() {
        BigDecimal averageSalary = new BigDecimal("600000");
        LocalDate startDate = LocalDate.of(2024, Month.MARCH, 4); // Monday
        LocalDate endDate = LocalDate.of(2024, Month.MARCH, 10); // Sunday
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, null, startDate, endDate);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(4, response.getPayableDays()); // 4 working days (March 8 is holiday, March 9-10 weekend)
    }
    
    @Test
    void calculate_WithHolidays_ShouldExcludeHolidays() {
        BigDecimal averageSalary = new BigDecimal("600000");
        LocalDate startDate = LocalDate.of(2024, Month.MAY, 1); // Holiday
        LocalDate endDate = LocalDate.of(2024, Month.MAY, 3); // After holiday
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, null, startDate, endDate);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(2, response.getPayableDays()); // May 1 is holiday, May 2-3 are working days
    }
    
    @Test
    void calculate_WithWeekendAndHolidays_ShouldExcludeBoth() {
        BigDecimal averageSalary = new BigDecimal("600000");
        LocalDate startDate = LocalDate.of(2024, Month.MAY, 1); // Holiday (Wednesday)
        LocalDate endDate = LocalDate.of(2024, Month.MAY, 5); // Sunday
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, null, startDate, endDate);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(2, response.getPayableDays()); // May 1 holiday, May 4-5 weekend, only May 2-3 working
    }
    
    @Test
    void calculate_WithZeroSalary_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                BigDecimal.ZERO, null, LocalDate.now(), LocalDate.now().plusDays(5));
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Average salary must be positive", exception.getMessage());
    }
    
    @Test
    void calculate_WithNullStartDate_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("100000"), null, null, LocalDate.now());
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Start date and end date must be provided", exception.getMessage());
    }
    
    @Test
    void calculate_WithNullEndDate_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("100000"), null, LocalDate.now(), null);
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Start date and end date must be provided", exception.getMessage());
    }
    
    @Test
    void calculate_WithStartDateAfterEndDate_ShouldThrowValidationException() {
        VacationCalculationRequest request = new VacationCalculationRequest(
                new BigDecimal("100000"), null, 
                LocalDate.now().plusDays(5), LocalDate.now());
        
        ValidationException exception = assertThrows(ValidationException.class, 
                () -> strategy.calculate(request));
        
        assertEquals("Start date must be before or equal to end date", exception.getMessage());
    }
    
    @Test
    void calculate_WithSameDayWorking_ShouldCountOneDay() {
        BigDecimal averageSalary = new BigDecimal("100000");
        LocalDate workingDay = LocalDate.of(2024, Month.MARCH, 4); // Monday
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, null, workingDay, workingDay);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(1, response.getPayableDays());
    }
    
    @Test
    void calculate_WithSameDayWeekend_ShouldCountZeroDays() {
        BigDecimal averageSalary = new BigDecimal("100000");
        LocalDate weekendDay = LocalDate.of(2024, Month.MARCH, 9); // Saturday
        
        VacationCalculationRequest request = new VacationCalculationRequest(
                averageSalary, null, weekendDay, weekendDay);
        
        VacationCalculationResponse response = strategy.calculate(request);
        
        assertNotNull(response);
        assertEquals(0, response.getPayableDays());
        assertEquals(BigDecimal.ZERO.setScale(2), response.getVacationPay());
    }
}

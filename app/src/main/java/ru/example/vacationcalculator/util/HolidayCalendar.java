package ru.example.vacationcalculator.util;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashSet;
import java.util.Set;

/**
 * Utility class for managing Russian Federation official holidays.
 * Contains a predefined set of public holidays that are excluded from vacation calculations.
 */
public class HolidayCalendar {
    
    private static final Set<LocalDate> HOLIDAYS = new HashSet<>();
    
    static {
        // New Year holidays
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 1));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 2));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 3));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 4));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 5));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 6));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 7));
        HOLIDAYS.add(LocalDate.of(2024, Month.JANUARY, 8));
        
        // Defender of the Fatherland Day
        HOLIDAYS.add(LocalDate.of(2024, Month.FEBRUARY, 23));
        
        // International Women's Day
        HOLIDAYS.add(LocalDate.of(2024, Month.MARCH, 8));
        
        // Spring and Labour Day
        HOLIDAYS.add(LocalDate.of(2024, Month.MAY, 1));
        HOLIDAYS.add(LocalDate.of(2024, Month.MAY, 9));
        
        // Russia Day
        HOLIDAYS.add(LocalDate.of(2024, Month.JUNE, 12));
        
        // Unity Day
        HOLIDAYS.add(LocalDate.of(2024, Month.NOVEMBER, 4));
    }
    
    /**
     * Checks if a given date is a public holiday.
     * 
     * @param date the date to check
     * @return true if the date is a holiday, false otherwise
     */
    public static boolean isHoliday(LocalDate date) {
        return HOLIDAYS.contains(date);
    }
    
    /**
     * Checks if a given date is a weekend (Saturday or Sunday).
     * 
     * @param date the date to check
     * @return true if the date is a weekend, false otherwise
     */
    public static boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek().getValue() >= 6;
    }
    
    /**
     * Checks if a given date is either a weekend or a public holiday.
     * 
     * @param date the date to check
     * @return true if the date is a non-working day, false otherwise
     */
    public static boolean isNonWorkingDay(LocalDate date) {
        return isWeekend(date) || isHoliday(date);
    }
}

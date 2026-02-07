package com.assignment3.hertzreservation.util;

import java.time.LocalDate;

public class DateUtil {

    public static boolean isWithinLastOneYear(LocalDate date) {
        return date.isAfter(LocalDate.now().minusYears(1));
    }


    public static boolean isRangeWithinRange(
        LocalDate start,
        LocalDate end,
        LocalDate validFrom,
        LocalDate validTo) {

    return !start.isBefore(validFrom) && !end.isAfter(validTo);
}

}

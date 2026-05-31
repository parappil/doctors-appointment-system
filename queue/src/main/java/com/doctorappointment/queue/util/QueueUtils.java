package com.doctorappointment.queue.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QueueUtils {
    
    public static String formatDateTimeForToken(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmm");
        return dateTime.format(formatter);
    }
    
    public static LocalDateTime parseDateTimeFromToken(String tokenDateTimeString) {
        // This would be used when we need to parse date-time strings back from tokens
        // For simplicity in current implementation, we're using string concatenation
        return null;
    }
}
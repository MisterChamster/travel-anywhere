package com.sabre.travelanywherebe.common;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Test data for POST /booking.
 * "valid request" from Homework/BE test cases: every field correct,
 * dates relative to the day of the test run.
 * Each call gets a unique email, so tests do not conflict with each other
 * (the backend keeps bookings in memory and has no DELETE endpoint).
 */
public final class BookingData {

    private BookingData() {
    }

    public static LocalDate today(int plusDays) {
        return LocalDate.now().plusDays(plusDays);
    }

    public static String uniqueEmail() {
        return "qa+" + UUID.randomUUID() + "@sabre.com";
    }

    public static Map<String, Object> validRequest() {
        Map<String, Object> body = new HashMap<>();
        body.put("hotelId", "100126882");
        body.put("hotelName", "Studio Krakow Lea by Renters");
        body.put("firstName", "Sabre");
        body.put("lastName", "Academy");
        body.put("birthDate", "1990-01-01");
        body.put("email", uniqueEmail());
        body.put("startDate", today(10).toString());
        body.put("endDate", today(12).toString());
        body.put("numberOfGuests", 2);
        return body;
    }
}

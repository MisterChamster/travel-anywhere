package com.sabre.travelanywherebe.scenarios;

import com.sabre.travelanywherebe.common.BaseApiTest;
import org.testng.annotations.Test;

import java.util.Map;

import static com.sabre.travelanywherebe.common.BookingData.today;
import static com.sabre.travelanywherebe.common.BookingData.validRequest;
import static org.hamcrest.Matchers.containsString;

/**
 * Homework/BE/decision_table_test_cases - "Booking Conflict"
 * New request: today+10 - today+12. The existing booking is created first
 * with POST, using the same (unique per test) email.
 */
public class BookingConflictDecisionTableTests extends BaseApiTest {

    private static final String CONFLICT_MESSAGE =
            "A booking already exists for this email within the specified date range.";

    private Map<String, Object> existingBookingInOtherHotel(String email, int startDay, int endDay) {
        Map<String, Object> existing = validRequest();
        existing.put("hotelId", "999999");
        existing.put("hotelName", "Other Hotel");
        existing.put("email", email);
        existing.put("startDate", today(startDay).toString());
        existing.put("endDate", today(endDay).toString());
        return existing;
    }

    @Test(description = "conflict_same_user_same_dates (K1): same user, same dates, different hotel")
    public void sameUserSameDatesDifferentHotelIsConflict() {
        Map<String, Object> request = validRequest();
        String email = (String) request.get("email");

        // precondition: existing booking in other hotel, today+10 .. today+12
        postBooking(existingBookingInOtherHotel(email, 10, 12))
                .then()
                .statusCode(200);

        postBooking(request)
                .then()
                .statusCode(409)
                .body(containsString(CONFLICT_MESSAGE));
    }

    @Test(description = "conflict_same_user_partial_overlap (K2): same user, partially overlapping dates, different hotel")
    public void sameUserPartialOverlapDifferentHotelIsConflict() {
        Map<String, Object> request = validRequest();
        String email = (String) request.get("email");

        // precondition: existing booking in other hotel, today+11 .. today+15
        postBooking(existingBookingInOtherHotel(email, 11, 15))
                .then()
                .statusCode(200);

        postBooking(request)
                .then()
                .statusCode(409)
                .body(containsString(CONFLICT_MESSAGE));
    }
}

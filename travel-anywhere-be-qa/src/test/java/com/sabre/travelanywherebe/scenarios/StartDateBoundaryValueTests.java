package com.sabre.travelanywherebe.scenarios;

import com.sabre.travelanywherebe.common.BaseApiTest;
import org.testng.annotations.Test;

import java.util.Map;

import static com.sabre.travelanywherebe.common.BookingData.today;
import static com.sabre.travelanywherebe.common.BookingData.validRequest;
import static org.hamcrest.Matchers.containsString;

/**
 * Homework/BE/boundary_value_test_cases
 * Start Date must be today
 * Boundary: yesterday (invalid) | today (valid, on the limit) | tomorrow (valid).
 * End date stays at today+12, so only the start date decides the result.
 */
public class StartDateBoundaryValueTests extends BaseApiTest {

    @Test(description = "start_date_yesterday: start date yesterday is rejected")
    public void startDateYesterdayIsRejected() {
        Map<String, Object> request = validRequest();
        request.put("startDate", today(-1).toString());

        postBooking(request)
                .then()
                .statusCode(400)
                .body(containsString("Start date must be today or in the future"));
    }

    @Test(description = "start_date_today: start date today is accepted")
    public void startDateTodayIsAccepted() {
        Map<String, Object> request = validRequest();
        request.put("startDate", today(0).toString());

        postBooking(request)
                .then()
                .statusCode(200);
    }

    @Test(description = "start_date_tomorrow: start date tomorrow is accepted")
    public void startDateTomorrowIsAccepted() {
        Map<String, Object> request = validRequest();
        request.put("startDate", today(1).toString());

        postBooking(request)
                .then()
                .statusCode(200);
    }
}

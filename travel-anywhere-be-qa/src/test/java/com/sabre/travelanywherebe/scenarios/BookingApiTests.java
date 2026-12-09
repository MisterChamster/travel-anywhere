package com.sabre.travelanywherebe.scenarios;

import com.sabre.travelanywherebe.common.BaseApiTest;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static com.sabre.travelanywherebe.common.BookingData.validRequest;
import static org.hamcrest.Matchers.containsString;

public class BookingApiTests extends BaseApiTest {

    @Test
    public void testCreateBookingHappyPath() {
        // dates relative to today and a unique email (see BookingData),
        // so the test does not expire and does not conflict on re-run
        postBooking(validRequest())
                .then()
                .statusCode(200)
                .body(containsString("Booking created successfully"));
    }

    @Test
    public void testGetBookings() {
        RestAssured.get("/booking")
                .then()
                .statusCode(200);
    }
}

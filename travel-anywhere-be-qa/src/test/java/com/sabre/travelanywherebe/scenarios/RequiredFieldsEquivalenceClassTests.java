package com.sabre.travelanywherebe.scenarios;

import com.sabre.travelanywherebe.common.BaseApiTest;
import org.testng.annotations.Test;

import java.util.Map;

import static com.sabre.travelanywherebe.common.BookingData.validRequest;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.matchesPattern;

/**
 * Homework/BE/equivalence_class_test_cases - "Required Fields"
 * Classes: invalid (required field empty) | valid (all fields correct).
 */
public class RequiredFieldsEquivalenceClassTests extends BaseApiTest {

    private static final String UUID_PATTERN =
            "(?s).*[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}.*";

    @Test(description = "required_hotel_id_empty: empty hotel ID is rejected")
    public void emptyHotelIdIsRejected() {
        Map<String, Object> request = validRequest();
        request.put("hotelId", "");

        postBooking(request)
                .then()
                .statusCode(400)
                .body(containsString("Hotel ID is required"));
    }

    @Test(description = "required_all_fields_valid: request with all required fields filled correctly is accepted")
    public void requestWithAllRequiredFieldsIsAccepted() {
        postBooking(validRequest())
                .then()
                .statusCode(200)
                .body(matchesPattern(UUID_PATTERN));
    }
}

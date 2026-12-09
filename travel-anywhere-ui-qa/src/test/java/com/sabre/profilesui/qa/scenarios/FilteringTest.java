package com.sabre.profilesui.qa.scenarios;

import com.sabre.profilesui.qa.common.PlaywrightRunner;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sabre.profilesui.qa.components.page.BookingFormPage;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// NOTE: despite the name, this class tests the booking form; test1 = same scenario as BasicTests.test1
public class FilteringTest extends PlaywrightRunner {

    @Test(description = "valid booking is created and shown on Bookings page")
    public void test1() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            BookingFormPage form = openBookingForm(page);
            String email = uniqueEmail();

            form.fill("First Name", "LastName", "2008-01-01", email, today(10), today(12), "5");
            String hotelName = form.getHotelName();
            form.submit();

            assertThat(page).hasURL(Pattern.compile(".*/bookings$"));
            Locator booking = page.locator(".list-group-item")
                    .filter(new Locator.FilterOptions().setHasText(email));
            assertThat(booking.locator(".hotelName")).hasText(hotelName);
        }
    }

    @Test(description = "empty first name shows required message")
    public void testRequiredFirstName() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            BookingFormPage form = openBookingForm(page);

            form.submit();   // empty form

            assertThat(form.errorOf("firstNameGroup")).hasText("Required");
        }
    }
}

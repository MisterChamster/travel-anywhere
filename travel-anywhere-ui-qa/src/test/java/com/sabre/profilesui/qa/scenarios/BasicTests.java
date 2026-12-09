package com.sabre.profilesui.qa.scenarios;

import com.sabre.profilesui.qa.common.PlaywrightRunner;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sabre.profilesui.qa.components.page.BookingFormPage;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTests extends PlaywrightRunner {

    @Test(description = "valid booking is created and shown on Bookings page")
    public void test1() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            BookingFormPage form = openBookingForm(page);
            String email = uniqueEmail();

            form.fill("First Name", "LastName", "2008-01-01", email, today(10), today(12), "5");
            String hotelName = form.getHotelName();
            form.submit();

            // success -> redirect to /bookings, booking with our email is on the list
            assertThat(page).hasURL(Pattern.compile(".*/bookings$"));
            Locator booking = page.locator(".list-group-item")
                    .filter(new Locator.FilterOptions().setHasText(email));
            assertThat(booking.locator(".hotelName")).hasText(hotelName);
        }
    }

    @Test(description = "booking with negative number of guests is rejected by the form")
    public void test2() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            BookingFormPage form = openBookingForm(page);

            form.fill("First Name", "LastName", "2008-01-01", uniqueEmail(), today(10), today(12), "-1");
            form.submit();

            assertThat(form.errorOf("numberOfGuestsGroup")).hasText("At least one guest is required");
        }
    }
}

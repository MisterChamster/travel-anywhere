package com.sabre.profilesui.qa.scenarios;

import com.sabre.profilesui.qa.common.PlaywrightRunner;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sabre.profilesui.qa.components.page.BookingFormPage;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// NOTE: despite the name, this class tests the booking form
public class FilteringTest extends PlaywrightRunner {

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

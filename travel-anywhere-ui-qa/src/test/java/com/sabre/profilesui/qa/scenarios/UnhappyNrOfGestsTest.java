package com.sabre.profilesui.qa.scenarios;

import com.sabre.profilesui.qa.common.PlaywrightRunner;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sabre.profilesui.qa.components.page.BookingFormPage;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// NOTE: same scenario as BasicTests.test2
public class UnhappyNrOfGestsTest extends PlaywrightRunner {

    @Test(description = "booking with negative number of guests is rejected by the form")
    public void test1() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            BookingFormPage form = openBookingForm(page);

            form.fill("First Name", "LastName", "2008-01-01", uniqueEmail(), today(10), today(12), "-1");
            form.submit();

            assertThat(form.errorOf("numberOfGuestsGroup")).hasText("At least one guest is required");
        }
    }
}

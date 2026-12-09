package com.sabre.profilesui.qa.common;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitUntilState;
import com.sabre.profilesui.qa.components.page.BookingFormPage;
import com.sabre.profilesui.qa.components.page.MainPage;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Common setup for UI tests (single runner - replaces PlaywriteRunner).
 * Requires running UI (default http://localhost:3000), BE and -DatkToken=...
 * UI address can be changed with -DbaseUrl=...
 */
public abstract class PlaywrightRunner {

    protected static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:3000");
    protected static final String atkToken = System.getProperty("atkToken");

    protected static Page SetupLogin(Playwright playwright) {
        if (atkToken == null || atkToken.isBlank()) {
            throw new IllegalStateException("Missing ATK token: run tests with -DatkToken=...");
        }
        Page page = getPage(playwright);
        // Wait until Next.js finishes loading the page (hydration). Before that the
        // React onSubmit handler is not attached and clicking "Login" only reloads /login.
        page.navigate(BASE_URL + "/login",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE));
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("ATK Token")).fill(atkToken);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
        // successful login: atkCookie is set and the app redirects to the main page
        page.waitForURL(url -> !url.contains("/login"));
        return page;
    }

    protected static Page getPage(Playwright playwright) {
        // browser is closed together with playwright (try-with-resources in tests)
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false));
        BrowserContext context = browser.newContext();
        return context.newPage();
    }

    /** Login -> click on map -> "Order" on the first hotel. */
    protected static BookingFormPage openBookingForm(Page page) {
        return new MainPage(page)
                .clickOnMap()
                .orderFirstHotel();
    }

    /** Unique email, so repeated runs do not get 409 conflict from BE. */
    protected static String uniqueEmail() {
        return "qa+" + UUID.randomUUID() + "@sabre.com";
    }

    protected static LocalDate today(int plusDays) {
        return LocalDate.now().plusDays(plusDays);
    }
}

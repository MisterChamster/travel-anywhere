package com.sabre.profilesui.qa.components.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.time.LocalDate;

/** Hotel reservation form: /form/{hotelId} */
public class BookingFormPage {
    private final Page page;

    public BookingFormPage(Page page) {
        this.page = page;
        page.waitForURL("**/form/**");
    }

    private Locator textbox(String name) {
        return page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(name));
    }

    public BookingFormPage fill(String firstName, String lastName, String birthDate, String email,
                                LocalDate startDate, LocalDate endDate, String numberOfGuests) {
        textbox("First name").fill(firstName);
        textbox("Last name").fill(lastName);
        textbox("Birth Date").fill(birthDate);
        textbox("Email").fill(email);
        textbox("Start Date").fill(startDate.toString());
        textbox("End Date").fill(endDate.toString());
        page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Number Of Guests"))
                .fill(numberOfGuests);
        return this;
    }

    public String getHotelName() {
        return page.locator(".hotelName").textContent();
    }

    public void submit() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
    }

    /** Validation message of a field group, e.g. "firstNameGroup", "numberOfGuestsGroup". */
    public Locator errorOf(String groupClass) {
        return page.locator("." + groupClass + " .invalid-feedback");
    }
}

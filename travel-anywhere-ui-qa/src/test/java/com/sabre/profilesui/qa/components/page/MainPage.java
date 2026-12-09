package com.sabre.profilesui.qa.components.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.sabre.profilesui.qa.components.LocationList;

public class MainPage {
    private final Page page;
    private final LocationList locationList;

    public MainPage(Page page) {
        this.page = page;
        this.locationList = new LocationList(page);
    }

    public MainPage open(String baseUrl) {
        page.navigate(baseUrl + "/");
        return this;
    }

    public MainPage clickOnMap() {
        page.locator("div").filter(new Locator.FilterOptions().setHasText("+− Leaflet | © OpenStreetMap")).nth(3).click();
        return this;
    }

    /** Checks/unchecks category filter: "hotel", "air", "rail", "car". */
    public MainPage setFilter(String category, boolean checked) {
        page.locator("input[name=\"" + category + "\"]").setChecked(checked);
        return this;
    }

    public BookingFormPage orderFirstHotel() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Order")).first().click();
        return new BookingFormPage(page);
    }

    public LocationList getLocationList() {
        return locationList;
    }
}

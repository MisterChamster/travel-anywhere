package com.sabre.profilesui.qa;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MainPage {
    private static Page page;
    locationList locationList;

    public MainPage(Page page) {
        this.page = page;
        locationList = new LocationList(page);
    }

    public MainPage open() {
        page.navigate("http://localhost:3000/");
        return this;
    }

    public MainPage clickOnMap() {
        page.locator("div").filter(new Locator.FilterOptions().setHasText("+− Leaflet | © OpenStreetMap")).nth(3).click();
        return this
    }

    public LocationList getLocationList() {
        return locationList;
    }
}
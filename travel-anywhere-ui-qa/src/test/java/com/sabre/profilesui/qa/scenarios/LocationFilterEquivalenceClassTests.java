package com.sabre.profilesui.qa.scenarios;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sabre.profilesui.qa.common.PlaywrightRunner;
import com.sabre.profilesui.qa.components.LocationList;
import com.sabre.profilesui.qa.components.page.MainPage;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Set;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/**
 * Homework/UI/equivalence_class_test_cases - "Location Filtering"
 * Classes: some categories active | no category active | all categories active.
 */
public class LocationFilterEquivalenceClassTests extends PlaywrightRunner {

    private static final String NO_RESULTS_MESSAGE =
            "No results found. Click on map to select different location.";

    @Test(description = "filter_only_rail_and_car: only rail and car filters active shows only RAIL and CAR locations")
    public void onlyRailAndCarFiltersShowOnlyRailAndCar() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            MainPage mainPage = new MainPage(page)
                    .setFilter("hotel", false)
                    .setFilter("air", false)
                    .setFilter("rail", true)
                    .setFilter("car", true)
                    .clickOnMap();

            List<String> categories = mainPage.getLocationList().getCategories();

            assertFalse(categories.isEmpty(), "result list is empty");
            assertTrue(Set.of("RAIL", "CAR").containsAll(categories),
                    "unexpected categories on the list: " + categories);
        }
    }

    @Test(description = "filter_none_active: no filter active shows empty list with information message")
    public void noFilterActiveShowsEmptyListWithMessage() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            MainPage mainPage = new MainPage(page).clickOnMap();
            LocationList list = mainPage.getLocationList();

            // precondition: search returned locations (all filters active by default)
            list.locations().first().waitFor();

            mainPage.setFilter("hotel", false)
                    .setFilter("air", false)
                    .setFilter("rail", false)
                    .setFilter("car", false);

            assertThat(list.locations()).hasCount(0);
            // expected to FAIL: the list is empty, but the UI shows no information
            // (ResultList shows the message only when the search itself returns nothing)
            assertThat(list.emptyResultsMessage()).hasText(NO_RESULTS_MESSAGE);
        }
    }
}

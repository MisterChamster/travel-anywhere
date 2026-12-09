package com.sabre.profilesui.qa.scenarios;

import com.sabre.profilesui.qa.common.PlaywrightRunner;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sabre.profilesui.qa.components.page.MainPage;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Set;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TestListFiltering extends PlaywrightRunner {

    @Test(description = "with only rail and car filters checked, list shows only RAIL and CAR")
    public void test1() {
        try (Playwright playwright = Playwright.create()) {
            Page page = SetupLogin(playwright);
            MainPage mainPage = new MainPage(page)
                    .setFilter("hotel", false)
                    .setFilter("air", false)
                    .setFilter("rail", true)
                    .setFilter("car", true)
                    .clickOnMap();

            List<String> categories = mainPage.getLocationList().getCategories();
            Set<String> allowed = Set.of("RAIL", "CAR");

            assertFalse(categories.isEmpty(), "result list is empty");
            assertTrue(allowed.containsAll(categories), "unexpected categories on the list: " + categories);
        }
    }
}

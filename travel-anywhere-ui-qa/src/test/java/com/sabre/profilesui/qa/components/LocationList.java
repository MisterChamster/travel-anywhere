package com.sabre.profilesui.qa.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

/** Search results panel on the right side of the main page. */
public class LocationList {
    private final Page page;

    public LocationList(Page page) {
        this.page = page;
    }

    /**
     * Waits for the results and returns categories of displayed locations,
     * e.g. ["RAIL", "CAR"] (UI shows "Category: RAIL").
     */
    public List<String> getCategories() {
        page.locator(".location").first().waitFor();
        return page.locator(".location .category").allTextContents().stream()
                .map(text -> text.replace("Category:", "").trim())
                .toList();
    }

    /** All locations currently displayed on the list. */
    public Locator locations() {
        return page.locator(".searchResultList .location");
    }

    /** "No results found. Click on map to select different location." panel. */
    public Locator emptyResultsMessage() {
        return page.locator(".searchResultList .emptyResults");
    }
}

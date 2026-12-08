package com.sabre.profilesui.qa;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.Test;

import java.util.List;


import static org.testng.AssertJUnit.assertTrue;


public class TestListFiltering extends PlaywriteRunner {

    @Test
    public void test1() {
        try (Playwright playwright = Playwright.create()) {

            Page page = SetupLogin(playwright);
            setFiltering(page, false, false, true, true);
//            LocateAndOpenMap(page);

            List<String> allowed = List.of("RAILS");

            Locator items = page.locator(".category");
            List<String> texts = items.allTextContents();

            boolean isEmptyList = isListEmpty(items);
            boolean onlyAllawed = true;
            System.out.println(texts);
            for (String t : texts) {
                System.out.println(t);
                if (!allowed.contains(t.trim().toLowerCase())) {
                    onlyAllawed = false;
                    break;
                }
            }
            System.out.println(isEmptyList);
            assertTrue(!isEmptyList);

            System.out.println(onlyAllawed);
            assertTrue(onlyAllawed);
        }
    }

    private static void setFiltering(Page page, boolean isHotelSelected, boolean isAirSelected, boolean isRailSelected, boolean isCarSelected) {
        if(!isHotelSelected){
            page.locator("input[name=\"hotel\"]").uncheck();
        }
        if(!isAirSelected){
            page.locator("input[name=\"air\"]").uncheck();
        }
        if(!isRailSelected){
            page.locator("input[name=\"rail\"]").uncheck();
        }
        if(!isCarSelected){
            page.locator("input[name=\"car\"]").uncheck();
        }
    }

    public boolean isListEmpty(Locator locator) {
        return locator.count() == 0;
    }
}

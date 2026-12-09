package com.sabre.profilesui.qa;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public abstract class PlaywrightRunner {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    static String atkToken = System.getProperty("atkToken");

    @BeforeClass(alwaysRun = true)
    public void initializePlaywright() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        page = browser.newContext().newPage();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        page.close();
        browser.close();
        playwright.close();
    }
}
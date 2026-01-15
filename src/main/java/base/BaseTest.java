package base;

import com.microsoft.playwright.*;
import org.testng.annotations.*;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    public Page page;

    @BeforeClass
    public void setupClass() {
        // Initialize Playwright and Browser
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false) // set true if you want headless
                .setSlowMo(50));    // optional: slow down actions for visibility
    }

    @BeforeMethod
    public void setupMethod() {
        // Create a new browser context for isolation
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1280, 720)); // optional: set viewport size
        page = context.newPage();
        page.setDefaultTimeout(10000); // optional: set default timeout
    }

    @AfterMethod
    public void tearDownMethod() {
        if (page != null) page.close();
        if (context != null) context.close();
    }

    @AfterClass
    public void tearDownClass() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}

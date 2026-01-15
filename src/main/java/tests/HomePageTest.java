package tests;

import base.BaseTest;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    private HomePage homePage;
    private final String expectedTitle =
            "Ahika - The Destination for Indian Ethnic Wear for Women";

    @BeforeClass
    public void setUpTest() {
        homePage = new HomePage(page);
        homePage.navigateToHomePage();
    }

    @Test(priority = 1, groups = {"home", "smoke"})
    public void verifyHomePageLoads() {
        Assert.assertTrue(page.url().contains("ahika.in"), "Homepage did not load correctly");
    }

    @Test(priority = 2, groups = {"home", "smoke"})
    public void verifyAndAcceptPopup() {
        homePage.acceptPopupIfPresent();
        Assert.assertTrue(true, "Popup handled successfully");
    }

    @Test(priority = 3, groups = {"home"})
    public void verifyHomePageTitle() {
        String actualTitle = homePage.getHomePageTitle();
        System.out.println("Page Title: " + actualTitle);
        Assert.assertEquals(actualTitle, expectedTitle, "Homepage title mismatch");
    }

    @Test(priority = 4, groups = {"home"})
    public void verifyLogoVisibility() {
        Assert.assertTrue(homePage.isLogoVisible(), "Logo is not visible on homepage");
    }

    @Test(priority = 5, groups = {"home"})
    public void verifyAnchorTagsPresence() {
        int anchorCount = homePage.getAnchorCount();
        System.out.println("Total anchor tags: " + anchorCount);
        Assert.assertTrue(anchorCount > 0, "No anchor tags found on homepage");
    }

    @Test(priority = 6, groups = {"home"})
    public void printAllAnchorTexts() {
        homePage.printAllAnchorText();
        Assert.assertTrue(true, "Anchor texts printed successfully");
    }

    @Test(priority = 7, groups = {"home"})
    public void verifySwatchListPresence() {
        boolean result = homePage.clickProductFromSwatch("Yellow");
        Assert.assertTrue(result, "Swatch list not found or product not available");
        page.goBack();
    }

    @Test(priority = 8, groups = {"home"})
    public void verifyProductClickUsingPartialText() {
        boolean clicked = homePage.clickProductFromSwatch("Yellow");
        Assert.assertTrue(clicked, "Failed to click product using partial text");
    }

    @Test(priority = 9, groups = {"home"})
    public void verifyProductPageNavigation() {
        Assert.assertFalse(page.title().equals(expectedTitle), "Product page did not open after clicking product");
    }

    @Test(priority = 10, groups = {"home"})
    public void verifyBackNavigationToHomePage() {
        page.goBack();
        Assert.assertEquals(homePage.getHomePageTitle(), expectedTitle, "Failed to navigate back to homepage");
    }
}

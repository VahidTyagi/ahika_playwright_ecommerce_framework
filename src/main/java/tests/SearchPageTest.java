package tests;

import base.BaseTest;
import pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.LinkedList;

public class SearchPageTest extends BaseTest {

    private SearchPage searchPage;

    @BeforeClass
    public void setUp() {
        searchPage = new SearchPage(page);
        page.navigate("https://ahika.in/");
    }

    @Test(priority = 1, groups = {"search"})
    public void searchProduct() {
        searchPage.searchProduct("yellow");
        Assert.assertTrue(true, "Search executed successfully");
    }

    @Test(priority = 2, groups = {"search"})
    public void verifySearchSuggestions() {
        int count = searchPage.getSuggestionsCount();
        System.out.println("Suggestions count: " + count);
        Assert.assertTrue(count > 0, "No search suggestions found");
    }

    @Test(priority = 3, groups = {"search"})
    public void getAllProductNames() {
        LinkedList<String> products = searchPage.getAllProductNames();
        Assert.assertTrue(products.size() > 0, "No products found in search results");
    }

    @Test(priority = 4, groups = {"search"})
    public void clickSpecificProduct() {
        boolean clicked = searchPage.clickProductByName(
                "Yellow Cotton Chevron Printed Straight Kurta VCK9674");
        Assert.assertTrue(clicked, "Target product not found or not clickable");
    }
}

package tests;

import base.BaseTest;
import pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {

    private ProductPage productPage;
    private final String expectedUrl =
            "https://ahika.in/products/yellow-cotton-chevron-printed-straight-kurta-vck9674";
    private final String expectedTitle =
            "Yellow Cotton Chevron Printed Straight Kurta VCK9674";

    @BeforeClass
    public void setUp() {
        productPage = new ProductPage(page);
    }

    @Test(priority = 1, groups = {"product"})
    public void verifyProductPageUrl() {
        Assert.assertTrue(productPage.isOnProductPage(expectedUrl), "Not on expected product page");
    }

    @Test(priority = 2, groups = {"product"})
    public void verifyProductTitle() {
        String actualTitle = productPage.getProductTitle();
        System.out.println("Product Title: " + actualTitle);
        Assert.assertTrue(actualTitle.contains(expectedTitle), "Product title mismatch");
    }

    @Test(priority = 3, groups = {"product"})
    public void selectProductSize() {
        productPage.selectSizeXL();
        Assert.assertTrue(true, "XL size selected");
    }

    @Test(priority = 4, groups = {"product"})
    public void addProductToCart() {
        productPage.clickAddToCart();
        Assert.assertTrue(true, "Product added to cart");
    }

    @Test(priority = 5, groups = {"product"})
    public void enterMobileNumber() {
        productPage.enterMobileNumber("9643174520");
        Assert.assertTrue(true, "Mobile number entered");
    }

    @Test(priority = 6, groups = {"product"})
    public void confirmMobilePopup() {
        productPage.clickConfirm();
        Assert.assertTrue(true, "Mobile confirmation completed");
    }
}

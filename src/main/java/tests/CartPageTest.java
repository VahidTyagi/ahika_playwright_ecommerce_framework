package tests;

import base.BaseTest;
import pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CartPageTest extends BaseTest {

    private CartPage cartPage;
    private final String expectedProduct =
            "Yellow Cotton Chevron Printed Straight Kurta";

    @BeforeClass
    public void setUp() {
        cartPage = new CartPage(page);
    }

    @Test(priority = 1, groups = {"cart"})
    public void clickViewCart() {
        cartPage.clickViewCart();
        Assert.assertTrue(true, "View Cart clicked");
    }

    @Test(priority = 2, groups = {"cart"})
    public void verifyCartPageTitle() {
        String title = cartPage.getCartPageTitle();
        System.out.println("Cart Page Title: " + title);
        Assert.assertTrue(title.toLowerCase().contains("cart"), "Not on cart page");
    }

    @Test(priority = 3, groups = {"cart"})
    public void verifyProductInCart() {
        Assert.assertTrue(cartPage.verifyProductInCart(expectedProduct), "Incorrect product found in cart");
    }

    @Test(priority = 4, groups = {"cart"})
    public void clickCheckout() {
        cartPage.clickCheckout();
        Assert.assertTrue(true, "Checkout button clicked");
    }

    @Test(priority = 5, groups = {"cart"})
    public void verifyCheckoutPage() {
        Assert.assertTrue(cartPage.isOnCheckoutPage(), "Not navigated to checkout page");
    }
}

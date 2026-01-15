package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

public class CartPage {

    private Page page;

    // Locators
    private Locator viewCartBtn;
    private Locator cartProductName;
    private Locator checkoutBtn;

    public CartPage(Page page) {
        this.page = page;
        this.viewCartBtn =
                page.locator("/html/body/cart-drawer/div/div[2]/div[2]/div[2]/a");
        this.cartProductName =
                page.locator("/html/body/main/div[1]/cart-items/form/div/div/table/tbody/tr/td[2]/a");
        this.checkoutBtn =
                page.locator(".cart__checkout-button");
    }

    // test1: Click View Cart
    public void clickViewCart() {
        viewCartBtn.click();
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    // test2: Get cart page title
    public String getCartPageTitle() {
        return page.title();
    }

    // test3: Verify correct product in cart
    public boolean verifyProductInCart(String expectedProduct) {
        String actualProduct = cartProductName.textContent();
        return actualProduct != null &&
               actualProduct.contains(expectedProduct);
    }

    // test4: Click Checkout
    public void clickCheckout() {
        checkoutBtn.click();
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    // test5: Verify checkout page
    public boolean isOnCheckoutPage() {
        return page.url().contains("checkout");
    }
}

package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

public class ProductPage {

    private Page page;

    // Locators
    private Locator sizeXL;
    private Locator addToCartBtn;
    private Locator mobileInput;
    private Locator confirmBtn;

    public ProductPage(Page page) {
        this.page = page;
        this.sizeXL =
                page.locator("text=XL");
        this.addToCartBtn =
                page.locator("/html/body/main/section[1]/section/div/div[2]/div/div[8]/product-form/form/div/button");
        this.mobileInput =
                page.locator("/html/body/div[15]/div/div/div[4]/div/div/input");
        this.confirmBtn =
                page.locator("#wa-optin-widget-confirm-btn");
    }

    // test5: Verify product page URL
    public boolean isOnProductPage(String expectedUrl) {
        return page.url().equalsIgnoreCase(expectedUrl);
    }

    // test6: Get product page title
    public String getProductTitle() {
        return page.title();
    }

    // test7: Select XL size
    public void selectSizeXL() {
        sizeXL.click();
    }

    // test8: Click Add to Cart
    public void clickAddToCart() {
        addToCartBtn.click();
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    // test9: Enter mobile number
    public void enterMobileNumber(String mobile) {
        mobileInput.fill(mobile);
    }

    // test10: Confirm popup
    public void clickConfirm() {
        confirmBtn.click();
    }
}

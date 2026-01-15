package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.List;

public class HomePage {

    private Page page;

    // Locators
    private Locator allowPopupBtn;
    private Locator logo;
    private Locator allAnchors;
    private Locator swatchProducts;

    public HomePage(Page page) {
        this.page = page;
        this.allowPopupBtn =
                page.locator("/html/body/div[10]/dialog/div/div[2]/div/button[2]");
        this.logo =
                page.locator(".header__heading-logo");
        this.allAnchors =
                page.locator("a");
        this.swatchProducts =
                page.locator(".swatch-list a");
    }

    // Navigate to homepage
    public void navigateToHomePage() {
        page.navigate("https://ahika.in/");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    // Handle popup safely
    public void acceptPopupIfPresent() {
        try {
            allowPopupBtn.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(5000));
            allowPopupBtn.click();
        } catch (PlaywrightException e) {
            // Popup not present — safe to ignore
        }
    }

    // Get homepage title
    public String getHomePageTitle() {
        return page.title();
    }

    // Verify logo visibility
    public boolean isLogoVisible() {
        try {
            logo.first().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(5000));
            return logo.first().isVisible();
        } catch (PlaywrightException e) {
            return false;
        }
    }

    // Get anchor tags count
    public int getAnchorCount() {
        return allAnchors.count();
    }

    // Print all anchor tag text
    public void printAllAnchorText() {
        List<Locator> anchors = allAnchors.all();
        for (Locator anchor : anchors) {
            String text = anchor.textContent();
            if (text != null && !text.trim().isEmpty()) {
                System.out.println(text.trim());
            }
        }
    }

    // Verify swatch list is present
    public boolean isSwatchListPresent() {
        return swatchProducts.count() > 0;
    }

    // Click product from swatch list using partial match
    public boolean clickProductFromSwatch(String productKeyword) {
        List<Locator> products = swatchProducts.all();
        for (Locator product : products) {
            String text = product.textContent();
            if (text != null && text.toLowerCase()
                    .contains(productKeyword.toLowerCase())) {
                product.click();
                page.waitForLoadState(LoadState.DOMCONTENTLOADED);
                return true;
            }
        }
        return false;
    }

    // Verify navigation away from homepage
    public boolean isNavigatedFromHomePage(String homeTitle) {
        return !page.title().equals(homeTitle);
    }

    // Navigate back to homepage
    public void navigateBack() {
        page.goBack();
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }
}

package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

import java.util.LinkedList;
import java.util.List;

public class SearchPage {

    private Page page;

    // Locators
    private Locator searchIcon;
    private Locator searchSuggestions;
    private Locator productTitles;

    public SearchPage(Page page) {
        this.page = page;
        this.searchIcon =
                page.locator("/html/body/div[2]/sticky-header/header/div/details-modal[2]/div/div");
        this.searchSuggestions =
                page.locator(".gl-list__content");
        this.productTitles =
                page.locator(".gl-card-title");
    }

    // test1: Click search and type keyword
    public void searchProduct(String keyword) {
        searchIcon.click();
        page.keyboard().type(keyword);
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    // test2: Get all search suggestions
    public int getSuggestionsCount() {
        return searchSuggestions.count();
    }

    // test3: Get all product titles using LinkedList
    public LinkedList<String> getAllProductNames() {
        LinkedList<String> productList = new LinkedList<>();
        List<Locator> titles = productTitles.all();

        for (Locator title : titles) {
            String text = title.textContent();
            if (text != null && !text.trim().isEmpty()) {
                productList.add(text.trim());
                System.out.println(text.trim());
            }
        }
        return productList;
    }

    // test4: Click product by full or partial name
    public boolean clickProductByName(String productName) {
        List<Locator> titles = productTitles.all();
        for (Locator title : titles) {
            String text = title.textContent();
            if (text != null &&
                text.toLowerCase().contains(productName.toLowerCase())) {
                title.click();
                page.waitForLoadState(LoadState.DOMCONTENTLOADED);
                return true;
            }
        }
        return false;
    }
}

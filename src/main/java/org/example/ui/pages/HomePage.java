package org.example.ui.pages;

import org.example.ui.models.Product;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class HomePage {

    private final String signUpNav = "//a[@id='signin2']";
    private final String logInNav = "//a[@id='login2']";
    private final String cartNav = "//a[@id='cartur']";
    private final String contactNav = "//a[text()='Contact']";
    private final String welcomeUserText = "//a[@id='nameofuser']";

    private final String itemNames = "//h4[@class='card-title']/a";
    private final String itemPrices = "//h4[@class='card-title']/following-sibling::h5";
    private final String itemDescriptions = "//p[@class='card-text']";

    public void openSignUpModal() {
        $(byXpath(signUpNav)).shouldBe(clickable).click();
    }

    public void openLogInModal() {
        $(byXpath(logInNav)).shouldBe(clickable).click();
    }

    public void openCart() {
        $(byXpath(cartNav)).shouldBe(clickable).click();
    }

    public void openContactModal() {
        $(byXpath(contactNav)).shouldBe(clickable).click();
    }

    public String getWelcomeText() {
        return $(byXpath(welcomeUserText)).shouldBe(visible, Duration.ofSeconds(10)).text();
    }

    public void selectCategory(String categoryName) {
        $(byXpath("//a[@id='itemc' and text()='" + categoryName + "']")).shouldBe(clickable).click();
    }

    public List<String> getVisibleProductNames() {
        $(byXpath(itemNames)).shouldBe(visible, Duration.ofSeconds(10));
        return $$(byXpath(itemNames)).texts();
    }

    public void clickProductByName(String productName) {
        $(byXpath("//h4[@class='card-title']/a[text()='" + productName + "']")).shouldBe(clickable, Duration.ofSeconds(10)).click();
    }

    public List<Product> getAllProducts() {
        $(byXpath(itemNames)).shouldBe(visible, Duration.ofSeconds(10));
        List<Product> products = new ArrayList<>();

        List<String> names = $$(byXpath(itemNames)).texts();
        List<String> prices = $$(byXpath(itemPrices)).texts();
        List<String> descriptions = $$(byXpath(itemDescriptions)).texts();

        for (int i = 0; i < names.size(); i++) {
            Product product = new Product();
            product.setName(names.get(i));
            product.setPrice(Integer.parseInt(prices.get(i).replace("$", "")));
            product.setDescription(descriptions.get(i));
            products.add(product);
        }
        return products;
    }
}

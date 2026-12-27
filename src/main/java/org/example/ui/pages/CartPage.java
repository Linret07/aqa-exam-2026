package org.example.ui.pages;

import com.codeborne.selenide.Selenide;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class CartPage {

    private final String placeOrderBtn = "//button[text()='Place Order']";
    private final String orderName = "//input[@id='name']";
    private final String orderCountry = "//input[@id='country']";
    private final String orderCity = "//input[@id='city']";
    private final String orderCard = "//input[@id='card']";
    private final String orderMonth = "//input[@id='month']";
    private final String orderYear = "//input[@id='year']";
    private final String purchaseBtn = "//button[text()='Purchase']";
    private final String successMessage = "//h2[text()='Thank you for your purchase!']";

    public boolean isProductInCart(String productName) {
        return $(byXpath("//tr[@class='success']/td[text()='" + productName + "']"))
                .shouldBe(visible, Duration.ofSeconds(10))
                .is(visible);
    }

    public void deleteProductFromCart(String productName) {
        $(byXpath("//tr[@class='success']/td[text()='" + productName + "']/following-sibling::td/a[text()='Delete']"))
                .shouldBe(clickable)
                .click();
        Selenide.sleep(2000);
    }

    public boolean isProductAbsentInCart(String productName) {
        return !$(byXpath("//tr[@class='success']/td[text()='" + productName + "']")).is(visible);
    }

    public void placeOrder(String name, String country, String city, String card, String month, String year) {
        $(byXpath(placeOrderBtn)).shouldBe(clickable).click();
        $(byXpath(orderName)).shouldBe(visible).setValue(name);
        $(byXpath(orderCountry)).shouldBe(visible).setValue(country);
        $(byXpath(orderCity)).shouldBe(visible).setValue(city);
        $(byXpath(orderCard)).shouldBe(visible).setValue(card);
        $(byXpath(orderMonth)).shouldBe(visible).setValue(month);
        $(byXpath(orderYear)).shouldBe(visible).setValue(year);
        $(byXpath(purchaseBtn)).shouldBe(clickable).click();
    }

    public boolean isOrderSuccessful() {
        return $(byXpath(successMessage)).shouldBe(visible, Duration.ofSeconds(10)).is(visible);
    }
}

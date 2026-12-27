package org.example.ui.pages;

import org.example.ui.models.Product;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class ProductPage {

    private final String productName = "//h2[@class='name']";
    private final String productPrice = "//h3[@class='price-container']";
    private final String productDescription = "//div[@id='more-information']/p";
    private final String addToCartBtn = "//a[text()='Add to cart']";

    public Product getProductDetails() {
        $(byXpath(productName)).shouldBe(visible, Duration.ofSeconds(10));
        Product product = new Product();
        product.setName($(byXpath(productName)).text());
        product.setPrice(Integer.parseInt($(byXpath(productPrice)).text().replace("$", "").replace(" *includes tax", "")));
        product.setDescription($(byXpath(productDescription)).text());
        return product;
    }

    public void addToCart() {
        $(byXpath(addToCartBtn)).shouldBe(clickable, Duration.ofSeconds(10)).click();
    }
}

package org.example.ui.pages;

import org.example.ui.pages.CartPage;
import org.example.ui.pages.HomePage;
import org.example.ui.pages.ModalsPage;
import org.example.ui.pages.ProductPage;

public class Pages {

    private static HomePage homePage;
    private static ModalsPage modalsPage;
    private static ProductPage productPage;
    private static CartPage cartPage;

    public static HomePage homePage() {
        if (homePage == null) {
            homePage = new HomePage();
        }
        return homePage;
    }

    public static ModalsPage modalsPage() {
        if (modalsPage == null) {
            modalsPage = new ModalsPage();
        }
        return modalsPage;
    }

    public static ProductPage productPage() {
        if (productPage == null) {
            productPage = new ProductPage();
        }
        return productPage;
    }

    public static CartPage cartPage() {
        if (cartPage == null) {
            cartPage = new CartPage();
        }
        return cartPage;
    }
}

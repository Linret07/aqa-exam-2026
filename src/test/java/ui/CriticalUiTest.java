package ui;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.example.ui.pages.Pages.*;

@Tag("critical")
@Severity(SeverityLevel.CRITICAL)
public class CriticalUiTest extends BaseUiTest {

    private static final String UNIQUE_USER = "aqa_user_" + System.currentTimeMillis();
    private static final String PASSWORD = "Password123";

    @Test
    public void signUpTest() {
        homePage().openSignUpModal();
        modalsPage().registerUser(UNIQUE_USER, PASSWORD);
        String alertText = Selenide.confirm();
        Assertions.assertEquals("Sign up successful.", alertText);
    }

    @Test
    public void loginTest() {
        String user = "aqa_login_" + System.currentTimeMillis();
        homePage().openSignUpModal();
        modalsPage().registerUser(user, PASSWORD);
        Selenide.confirm();

        homePage().openLogInModal();
        modalsPage().loginUser(user, PASSWORD);
        Assertions.assertEquals("Welcome " + user, homePage().getWelcomeText());
    }

    @Test
    public void addItemToCartTest() {
        String itemName = "Samsung galaxy s6";
        homePage().clickProductByName(itemName);
        productPage().addToCart();
        Selenide.confirm();

        homePage().openCart();
        Assertions.assertTrue(cartPage().isProductInCart(itemName));
    }

    @Test
    public void fullPurchaseFlowTest() {
        String itemName = "Nokia lumia 1520";
        homePage().clickProductByName(itemName);
        productPage().addToCart();
        Selenide.confirm();

        homePage().openCart();
        Assertions.assertTrue(cartPage().isProductInCart(itemName));

        cartPage().placeOrder("Olena", "Ukraine", "Lviv", "4444555566667777", "12", "2026");
        Assertions.assertTrue(cartPage().isOrderSuccessful());
    }

    @Test
    public void deleteItemFromCartTest() {
        String itemName = "Nexus 6";
        homePage().clickProductByName(itemName);
        productPage().addToCart();
        Selenide.confirm();

        homePage().openCart();
        Assertions.assertTrue(cartPage().isProductInCart(itemName));

        cartPage().deleteProductFromCart(itemName);
        Assertions.assertTrue(cartPage().isProductAbsentInCart(itemName));
    }
}

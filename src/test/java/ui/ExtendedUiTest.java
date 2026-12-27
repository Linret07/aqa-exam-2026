package ui;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.example.ui.models.Product;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.example.ui.pages.Pages.*;

@Tag("extended")
@Severity(SeverityLevel.NORMAL)
public class ExtendedUiTest extends BaseUiTest {

    @Test
    public void filterPhonesCategoryTest() {
        homePage().selectCategory("Phones");
        Selenide.sleep(1000);
        List<String> products = homePage().getVisibleProductNames();
        Assertions.assertTrue(products.contains("Samsung galaxy s6"));
    }

    @Test
    public void filterLaptopsCategoryTest() {
        homePage().selectCategory("Laptops");
        Selenide.sleep(1000);
        List<String> products = homePage().getVisibleProductNames();
        Assertions.assertTrue(products.contains("Sony vaio i5"));
    }

    @Test
    public void filterMonitorsCategoryTest() {
        homePage().selectCategory("Monitors");
        Selenide.sleep(1000);
        List<String> products = homePage().getVisibleProductNames();
        Assertions.assertTrue(products.contains("Apple monitor 24"));
    }

    @Test
    public void verifyProductDetailsMatchHomeTest() {
        List<Product> homeProducts = homePage().getAllProducts();
        Product firstHomeProduct = homeProducts.get(0);

        homePage().clickProductByName(firstHomeProduct.getName());
        Product detailedProduct = productPage().getProductDetails();

        Assertions.assertEquals(firstHomeProduct, detailedProduct);
    }

    @Test
    public void sendContactFormTest() {
        homePage().openContactModal();
        modalsPage().sendContactForm("test@example.com", "Olena", "Hello, testing contact form!");
        String alertText = Selenide.confirm();
        Assertions.assertEquals("Thanks for the message!!", alertText);
    }
}

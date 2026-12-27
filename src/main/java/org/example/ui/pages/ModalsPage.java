package org.example.ui.pages;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class ModalsPage {

    private final String signUpUsername = "//input[@id='sign-username']";
    private final String signUpPassword = "//input[@id='sign-password']";
    private final String signUpSubmitBtn = "//button[text()='Sign up']";

    private final String loginUsername = "//input[@id='loginusername']";
    private final String loginPassword = "//input[@id='loginpassword']";
    private final String loginSubmitBtn = "//button[text()='Log in']";

    private final String contactEmail = "//input[@id='recipient-email']";
    private final String contactName = "//input[@id='recipient-name']";
    private final String contactMessage = "//textarea[@id='message-text']";
    private final String sendMessageBtn = "//button[text()='Send message']";

    public void registerUser(String username, String password) {
        $(byXpath(signUpUsername)).shouldBe(visible).setValue(username);
        $(byXpath(signUpPassword)).shouldBe(visible).setValue(password);
        $(byXpath(signUpSubmitBtn)).shouldBe(clickable).click();
    }

    public void loginUser(String username, String password) {
        $(byXpath(loginUsername)).shouldBe(visible).setValue(username);
        $(byXpath(loginPassword)).shouldBe(visible).setValue(password);
        $(byXpath(loginSubmitBtn)).shouldBe(clickable).click();
    }

    public void sendContactForm(String email, String name, String message) {
        $(byXpath(contactEmail)).shouldBe(visible).setValue(email);
        $(byXpath(contactName)).shouldBe(visible).setValue(name);
        $(byXpath(contactMessage)).shouldBe(visible).setValue(message);
        $(byXpath(sendMessageBtn)).shouldBe(clickable).click();
    }
}

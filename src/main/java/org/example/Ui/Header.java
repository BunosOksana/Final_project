package org.example.Ui;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class Header {

    private SelenideElement loginAndRegisterButton() {return $x("//button[text()='Вход и регистрация']");}
    private SelenideElement profileButton() {return $("button.circleSmall");}
    private SelenideElement userNameLabel() {return $(".profileText.name");}
    private SelenideElement logoutButton() {return $x("//button[text()='Выйти']");}
    private SelenideElement createAdvertismentButton() {return $x("//button[text()='Разместить объявление']");}

    public String getUserName() {
        return userNameLabel().getText();
    }

    public LoginPage clickLoginAndRegisterButton() {
        loginAndRegisterButton().click();
        LoginPage loginPage = page(LoginPage.class);
        return loginPage;
    }

    public PersonalPage clickProfileButton() {
        profileButton().click();
        PersonalPage personalPage = page(PersonalPage.class);
        return personalPage;
    }

    public CreateAdvertismentPage clickCreateAdvertismentButton() {
        createAdvertismentButton().click();
        CreateAdvertismentPage createAdvertismentPage = page(CreateAdvertismentPage.class);
        return createAdvertismentPage;
    }

    public Header shouldBeAuthorized() {
        profileButton().shouldBe(visible, Duration.ofSeconds(10));
        userNameLabel().shouldBe(visible);
        logoutButton().shouldBe(visible);
        return this;
    }
}

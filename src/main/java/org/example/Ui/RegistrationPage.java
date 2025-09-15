package org.example.Ui;

import com.codeborne.selenide.SelenideElement;
import org.example.Api.Models.UserRegisterRequest;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.page;

public class RegistrationPage {

    private SelenideElement emailInput() { return $x("//input[@name='email']"); }
    private SelenideElement passwordInput() { return $x("//input[@name='password']"); }
    private SelenideElement submitPasswordInput() { return $x("//input[@name='submitPassword']"); }
    private SelenideElement createAccountButton() { return $x("//button[text()='Создать аккаунт']"); }
    private SelenideElement registrationErrorLabel() { return $x("//span[text()='Ошибка']"); }

    public MainPage registerUser(UserRegisterRequest user) {
        fillInRegistrationData(user);
        return page(MainPage.class);
    }

    public RegistrationPage tryRegisterSameUser(UserRegisterRequest user) {
        fillInRegistrationData(user);
        return this;
    }

    public RegistrationPage shouldBeFailedRegistration() {
        registrationErrorLabel().shouldBe(visible);
        return this;
    }

    private void fillInRegistrationData(UserRegisterRequest user) {
        emailInput().setValue(user.getEmail());
        passwordInput().setValue(user.getPassword());
        submitPasswordInput().setValue(user.getSubmitPassword());
        createAccountButton().click();
    }
}

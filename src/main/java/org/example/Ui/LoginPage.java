package org.example.Ui;

import com.codeborne.selenide.SelenideElement;
import org.example.Api.Models.UserRegisterRequest;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.page;

public class LoginPage {
    public static final String LOGIN_PAGE_URL = "https://qa-desk.stand.praktikum-services.ru/login";

    private SelenideElement emailInput() { return $("input[name='email']"); }
    private SelenideElement passwordInput() { return $("input[name='password']"); }
    private SelenideElement loginButton() { return $x("//button[text()='Войти']"); }
    private SelenideElement registerButton() { return $x("//button[text()='Нет аккаунта']"); }

    public LoginPage openPage() {
        open(LOGIN_PAGE_URL);
        return this;
    }

    public MainPage loginUser(UserRegisterRequest user) {
        emailInput().setValue(user.getEmail());
        passwordInput().setValue(user.getPassword());
        loginButton().click();
        return page(MainPage.class);
    }

    public RegistrationPage clickRegisterButton() {
        registerButton().click();
        return page(RegistrationPage.class);
    }
}

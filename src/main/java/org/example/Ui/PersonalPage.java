package org.example.Ui;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class PersonalPage {

    private SelenideElement firstAdvertisementCard() { return $(".card"); }
    private SelenideElement editButton() { return firstAdvertisementCard().$(".editButton"); }
    private SelenideElement deleteButton() { return firstAdvertisementCard().$(".deleteButton"); }

    public PersonalPage shouldHaveAdvertisements() {
        firstAdvertisementCard().shouldBe(visible);
        return this;
    }

    public CreateAdvertismentPage editFirstAdvertisment() {
        editButton().shouldBe(exist).shouldBe(visible).click();

        return null;
    }

    public PersonalPage shouldHaveEditButton() {
        if (!editButton().exists()) {
            throw new AssertionError("Кнопка редактирования не найдена");
        }
        editButton().shouldBe(visible.because("Кнопка редактирования отображается"));
        return this;
    }

    public PersonalPage shouldHaveDeleteButton() {
        if (!deleteButton().exists()) {
            throw new AssertionError("Кнопка удаления не найдена");
        }
        deleteButton().shouldBe(visible.because("Кнопка удаления отобрадается"));
        return this;
    }
}

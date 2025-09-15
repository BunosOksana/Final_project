package org.example.Ui;

import com.codeborne.selenide.SelenideElement;
import org.example.Api.Models.CreateAdvertismentRequest;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.page;

public class CreateAdvertismentPage {

    private SelenideElement nameInput() {return $("input[name='name']");}
    private SelenideElement descriptionText() {return $("textarea[name='description']");}
    private SelenideElement priceInput() {return $("input[name='price']");}
    private SelenideElement publishButton() {return $x("//button[text()='Опубликовать']");}

    public MainPage createAdvertisment(CreateAdvertismentRequest ad) {
        nameInput().setValue(ad.getName());
        descriptionText().setValue(ad.getDescription());
        priceInput().setValue(String.valueOf(ad.getPrice()));
        publishButton().click();
        return page(MainPage.class);
    }
}

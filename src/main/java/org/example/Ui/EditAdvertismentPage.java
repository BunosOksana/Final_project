package org.example.Ui;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class EditAdvertismentPage {

    private SelenideElement titleLabel() {return $(".createListing_title__IFtFs");}

    public EditAdvertismentPage shouldHaveTitle(String expectedTitle) {
        titleLabel().shouldBe(visible).shouldHave(text(expectedTitle));
        return this;
    }
}

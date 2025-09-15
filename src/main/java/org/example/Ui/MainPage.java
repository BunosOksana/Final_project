package org.example.Ui;

import static com.codeborne.selenide.Selenide.open;

public class MainPage {
    public static final String HOME_PAGE_URL = "https://qa-desk.stand.praktikum-services.ru/";

    protected Header header = new Header();

    public MainPage openPage() {
        open(HOME_PAGE_URL);
        return this;
    }

    public Header getHeader() {
        return header;
    }
}

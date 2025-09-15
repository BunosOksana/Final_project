package org.example.Api;

import com.github.javafaker.Faker;
import java.util.Locale;

public class DataHelper {
    private final Faker faker;

    public DataHelper() {
        this.faker = new Faker(new Locale("en"));
    }

    public Models.UserRegisterRequest createRandomUser() {
        String password = faker.internet().password(8, 10, true, true, true);
        return new Models.UserRegisterRequest(
                faker.internet().emailAddress(),
                password,
                password
        );
    }

    public Models.CreateAdvertismentRequest createRandomAdvertisment() {
        return new Models.CreateAdvertismentRequest(
                faker.commerce().productName(),
                "Авто",
                "Новый",
                "Москва",
                faker.lorem().paragraph(2),
                faker.number().numberBetween(1000000, 1500000)
        );
    }
}

package org.example.Api;

import io.qameta.allure.Step;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;

public class ApiClient {
    public static String HOME_PAGE_URL= "https://qa-desk.stand.praktikum-services.ru/";
    private final RequestSpecification requestSpec;
    private final ResponseSpecification responseSpec;
    private static final RequestSpecification REQUEST_SPECIFICATION_TEMPLATE =
            new RequestSpecBuilder().setBaseUri(HOME_PAGE_URL).addHeader("Content-Type", "application/json").log(LogDetail.ALL).build();

    public ApiClient(String HOME_PAGE_URL) {
        this.HOME_PAGE_URL = HOME_PAGE_URL;
        this.requestSpec = new RequestSpecBuilder()
                .setBaseUri(HOME_PAGE_URL)
                .addHeader("Content-Type", "application/json")
                .log(LogDetail.ALL)
                .build();
        this.responseSpec = new ResponseSpecBuilder()
                .log(LogDetail.ALL)
                .build();
    }

    @Step("Регистрация пользователя")
    public ValidatableResponse registerUser(Models.UserRegisterRequest user) {
        return given()
                .spec(requestSpec)
                .body(user)
                .post("/api/signup")
                .then()
                .spec(responseSpec);
    }

    @Step("Логин пользователя и получение ответа")
    public ValidatableResponse loginUser(String email, String password) {
        return given()
                .spec(requestSpec)
                .body(new Models.UserRegisterRequest(email, password, password))
                .post("/api/signin")
                .then()
                .spec(responseSpec);
    }


    @Step("Получение accessToken")
    public String extractAccessToken(ValidatableResponse response) {
        String token = response.extract().path("token.access_token");
        if (token == null) {
            token = response.extract().path("access_token.access_token");
        }
        return token;
    }

    @Step("Получение id пользователя")
    public Integer extractIdUser(ValidatableResponse response) {
        return response.extract().path("user.id");
    }

//    401, нет прав для удаления
    @Step("Удаление пользователя")
    public static void deleteUser(String accessToken, Integer userId) {
        if (accessToken != null && !accessToken.isEmpty() && userId != null) {
            try {
                Response response = given()
                        .spec(REQUEST_SPECIFICATION_TEMPLATE)
                        .header("Authorization", "Bearer " + accessToken)
                        .post("/api/delete-user/" + userId)
                        .then()
                        .extract()
                        .response();

                int status = response.getStatusCode();
                if (status != 202 && status != 200) {
                    System.err.println("[WARNING] Не удалось удалить пользователя. Статус: " + status);
                }
            } catch (Exception e) {
                System.err.println("[ERROR] Ошибка при удалении пользователя: " + e.getMessage());
            }
        } else {
            System.err.println("[WARNING] Не удалось удалить пользователя: отсутствует accessToken или userId");
        }
    }
}

package Steps;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.example.Ui.Header;

public class RegistrationSteps {
    private final TestEnviroment testEnviroment;

    public RegistrationSteps(TestEnviroment testEnviroment) {
        this.testEnviroment = testEnviroment;
    }

    @Given("Создаются тестовые данные пользователя")
    public void generateTestUser() {
        testEnviroment.createdUser = testEnviroment.dataHelper.createRandomUser();
    }

    @Given("Пользователь зарегистрирован")
    public void userAlreadyRegistered() {
        testEnviroment.createdUser = testEnviroment.dataHelper.createRandomUser();
        var response = testEnviroment.apiClient.registerUser(testEnviroment.createdUser);
        testEnviroment.accessToken = testEnviroment.apiClient.extractAccessToken(response);
        testEnviroment.userId = testEnviroment.apiClient.extractIdUser(response);
    }

    @When("Пользователь открывает главную страницу")
    public void openHomePage() {
        testEnviroment.mainPage = testEnviroment.mainPage.openPage();
    }

    @When("Пользователь переходит на форму регистрации")
    public void navigateToRegistrationForm() {
        testEnviroment.registrationPage = testEnviroment.mainPage.getHeader()
                .clickLoginAndRegisterButton()
                .clickRegisterButton();
    }

    @When("Пользователь регистрируется")
    public void userRegister() {
        testEnviroment.mainPage = testEnviroment.registrationPage.registerUser(testEnviroment.createdUser);
    }

    @When("Пользователь регистрируется повторно")
    public void userRegisterWithSameCredentials() {
        testEnviroment.registrationPage.tryRegisterSameUser(testEnviroment.createdUser);
    }

    @Then("Имя авторизованного пользователя отображается")
    public void userNameInHeader() {
        Header header = testEnviroment.mainPage.getHeader();
        header.shouldBeAuthorized();
        Assertions.assertEquals("User.", header.getUserName(),
                "Дефолтное имя не совпадает");
    }

    @Then("Отображается ошибка регистрации")
    public void registrationError() {
        testEnviroment.registrationPage.shouldBeFailedRegistration();
    }

    @After
    public void tearDown() {
        testEnviroment.cleanup();
    }
}

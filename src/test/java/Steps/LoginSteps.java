package Steps;

import io.cucumber.java.After;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.ValidatableResponse;
import org.example.Ui.MainPage;

public class LoginSteps {
    private final TestEnviroment testEnviroment;

    public LoginSteps(TestEnviroment testEnviroment) {
        this.testEnviroment = testEnviroment;
    }

    @When("Пользователь открывает страницу входа")
    public void openLoginPage() {
        testEnviroment.loginPage = testEnviroment.loginPage.openPage();
    }

    @When("Польщователь вводит данные для авторизации")
    public void enterCredentials() {
        ValidatableResponse response = testEnviroment.apiClient.loginUser(
                testEnviroment.createdUser.getEmail(),
                testEnviroment.createdUser.getPassword()
        );
        testEnviroment.accessToken = testEnviroment.apiClient.extractAccessToken(response);
        testEnviroment.userId = testEnviroment.apiClient.extractIdUser(response);
        testEnviroment.mainPage = testEnviroment.loginPage.loginUser(testEnviroment.createdUser);
    }

    @Then("Пользователь успешно авторизован")
    public void userSuccessfullyLogin() {
        testEnviroment.mainPage = new MainPage();
        testEnviroment.mainPage.getHeader().shouldBeAuthorized();
    }

    @After
    public void tearDown() {
        testEnviroment.cleanup();
    }
}

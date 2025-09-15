package Steps;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.example.Api.DataHelper;
import org.example.Ui.PersonalPage;

public class AdvertismentSteps {
    private final TestEnviroment testEnviroment;
    private final DataHelper dataHelper;

    public AdvertismentSteps(TestEnviroment testEnviroment) {
        this.testEnviroment = testEnviroment;
        this.dataHelper = new DataHelper();
    }

    @Given("Пользователь авторизован")
    public void userIsLogin() {
        testEnviroment.mainPage = testEnviroment.loginPage.openPage()
                .loginUser(testEnviroment.createdUser);
        testEnviroment.mainPage.getHeader().shouldBeAuthorized();
        var response = testEnviroment.apiClient.loginUser(
                testEnviroment.createdUser.getEmail(),
                testEnviroment.createdUser.getPassword()
        );
        testEnviroment.accessToken = testEnviroment.apiClient.extractAccessToken(response);
        testEnviroment.userId = testEnviroment.apiClient.extractIdUser(response);
    }

    @Given("Пользователь имеет объявление")
    public void userHasAdvertisment() {
        testEnviroment.createdAd = dataHelper.createRandomAdvertisment();
        testEnviroment.createAdvertismentPage = testEnviroment.mainPage.getHeader()
                .clickCreateAdvertismentButton();
        testEnviroment.mainPage = testEnviroment.createAdvertismentPage.createAdvertisment(testEnviroment.createdAd);
    }

    @When("Создание нового объявления")
    public void userCreateAdvertisment() {
        testEnviroment.createdAd = dataHelper.createRandomAdvertisment();
        testEnviroment.createAdvertismentPage = testEnviroment.mainPage.getHeader()
                .clickCreateAdvertismentButton();
        testEnviroment.createAdvertismentPage.createAdvertisment(testEnviroment.createdAd);
    }

//    Баг, при нажатии открывается дровер создания объявления
    @When("Пользователь редактирует объявление")
    public void userEditsAdvertisment() {
        PersonalPage personalPage = testEnviroment.mainPage.getHeader()
                .shouldBeAuthorized()
                .clickProfileButton();
        personalPage.shouldHaveAdvertisements();
        testEnviroment.personalPage.shouldHaveEditButton();
        testEnviroment.createAdvertismentPage = testEnviroment.personalPage.editFirstAdvertisment();
    }

    @When("Пользователь просматривает свои объявления")
    public void userViewAdvertisment() {
        testEnviroment.personalPage = testEnviroment.mainPage.getHeader()
                .shouldBeAuthorized()
                .clickProfileButton();
    }

    @Then("Отображание объявления в профиле")
    public void advertismentInProfile() {
        testEnviroment.personalPage.shouldHaveAdvertisements();
    }

    @Then("Открывается форма редактирования объявления")
    public void editAdvertismentForm() {
        testEnviroment.editAdvertismentPage.shouldHaveTitle("Редактирование объявления");
    }

//    Баг, нет кнопки удаления объявления
    @Then("У объявления есть кнопка удаления")
    public void deleteButton() {
        PersonalPage personalPage = testEnviroment.mainPage.getHeader()
                .shouldBeAuthorized()
                .clickProfileButton();
        personalPage.shouldHaveAdvertisements();
        testEnviroment.personalPage.shouldHaveAdvertisements();
        testEnviroment.personalPage.shouldHaveDeleteButton();
    }

    @After
    public void tearDown() {
        testEnviroment.cleanup();
    }
}

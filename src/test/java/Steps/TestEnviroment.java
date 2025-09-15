package Steps;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.Api.ApiClient;
import org.example.Api.DataHelper;
import org.example.Api.Models;
import org.example.Ui.*;

import static org.example.Api.ApiClient.deleteUser;

public class TestEnviroment {
    public static final String BASE_URI = "https://qa-desk.stand.praktikum-services.ru";
    public String accessToken;
    public Integer userId;

    public final ApiClient apiClient;
    public final DataHelper dataHelper;

    public MainPage mainPage;
    public LoginPage loginPage;
    public RegistrationPage registrationPage;
    public Models.UserRegisterRequest createdUser;
    public Models.CreateAdvertismentRequest createdAd;
    public PersonalPage personalPage;
    public CreateAdvertismentPage createAdvertismentPage;
    public EditAdvertismentPage editAdvertismentPage;

    public TestEnviroment() {
        configureDriver();
        this.apiClient = new ApiClient(BASE_URI);
        this.dataHelper = new DataHelper();
        initPages();
    }

    private void initPages() {
        this.mainPage = new MainPage();
        this.loginPage = new LoginPage();
        this.registrationPage = new RegistrationPage();
        this.createAdvertismentPage = new CreateAdvertismentPage();
        this.personalPage = new PersonalPage();
        this.editAdvertismentPage=new EditAdvertismentPage();
    }

    private void configureDriver() {
        WebDriverManager.chromedriver().setup();
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        Configuration.browserSize = "maximize";
        Configuration.headless = false;
    }

    public void cleanup() {
        if (accessToken != null && userId != null) {
            deleteUser(accessToken, userId);
            System.out.println("Удаление пользователя с токеном: " + accessToken + " и ID: " + userId);
        } else {
            System.out.println("Токен или ID отсутствуют, удаление не выполнено. Token: " + accessToken + ", UserID: " + userId);
        }
        if (WebDriverRunner.hasWebDriverStarted()) {
            WebDriverRunner.closeWebDriver();
        }
    }
}

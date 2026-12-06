package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;

/**
 * Configuração comum aos testes Selenide da suite {@code TestSuite_87907}:
 * browser, tempos de espera e integração com o Allure Report.
 */
public abstract class BaseSelenideTest {

    /** Nickname usado nos testes. */
    protected static final String NICKNAME = "Pedro87907";

    /** Página inicial do Battleship, aberta antes de cada teste. */
    protected HomePage homePage;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 20000;
        Configuration.pageLoadTimeout = 60000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void openBattleship() {
        homePage = page(HomePage.class).openPage();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}

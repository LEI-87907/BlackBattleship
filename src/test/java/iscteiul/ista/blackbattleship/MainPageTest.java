package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Testes da página principal do site da JetBrains (exemplo fornecido no projeto),
 * com os localizadores e as esperas corrigidos para a versão atual do site.
 */
public class MainPageTest {

    /** Seletor da caixa de texto da pesquisa (o site já usou os dois atributos). */
    private static final String SEARCH_INPUT =
            "input[data-test-id='search-input'], input[data-test='search-input']";

    private WebDriver driver;
    private MainPage mainPage;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
        mainPage.closePopUp();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() {
        mainPage.openSearch();

        WebElement searchField = mainPage.visible(SEARCH_INPUT);
        searchField.sendKeys("Selenium");
        searchField.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("Selenium"));
        WebElement searchPageField = mainPage.visible(SEARCH_INPUT);
        assertEquals("Selenium", searchPageField.getDomProperty("value"));
    }

    @Test
    public void toolsMenu() {
        mainPage.openToolsMenu();

        WebElement menuPopup = mainPage.visible("div[data-test='main-submenu']");
        assertTrue(menuPopup.isDisplayed());
    }

    @Test
    public void navigationToAllTools() {
        mainPage.goToAllTools();

        wait.until(ExpectedConditions.urlContains("/products/"));
        assertTrue(driver.getCurrentUrl().contains("/products/"));
        wait.until(d -> d.getTitle().contains("All Developer Tools"));
        assertTrue(driver.getTitle().contains("All Developer Tools and Products by JetBrains"));
    }
}

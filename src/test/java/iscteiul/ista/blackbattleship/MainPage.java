package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da página principal do site da JetBrains.
 * <p>
 * Os localizadores originais deixaram de funcionar porque o site foi alterado:
 * o botão de aceitar cookies passou a ter mais classes CSS (o seletor por
 * igualdade exata do atributo {@code class} falhava) e existem agora vários
 * elementos com o mesmo {@code data-test}, alguns invisíveis (versão mobile do menu).
 * Por isso os localizadores passaram a usar apenas os atributos {@code data-test}
 * relevantes e os cliques passaram a esperar que o elemento esteja clicável.
 */
// page_url = https://www.jetbrains.com/
public class MainPage {

    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Item "Products" do menu principal (cabeçalho do site). */
    @FindBy(css = "div[data-test='main-menu-item'][data-test-marker='Products']")
    public WebElement seeDeveloperToolsButton;

    /** Ligação "All products"/"Find your tool" do submenu "Products". */
    @FindBy(css = "div[data-test='main-submenu'] a[data-test='suggestion-link']")
    public WebElement findYourToolsButton;

    /** Item "Products" do menu principal, que abre o submenu. */
    @FindBy(css = "div[data-test='main-menu-item'][data-test-marker='Products']")
    public WebElement toolsMenu;

    /** Botão (lupa) de pesquisa do cabeçalho. */
    @FindBy(css = "[data-test='site-header-search-action']")
    public WebElement searchButton;

    /** Botão "Accept All" da janela de consentimento de cookies. */
    @FindBy(css = "button.ch2-allow-all-btn")
    public WebElement cookieAllowButton;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    /**
     * Fecha a janela de consentimento de cookies clicando em "Accept All".
     * Se a janela não aparecer (por exemplo, porque os cookies já foram aceites),
     * o método não faz nada.
     */
    public void closePopUp() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.ch2-allow-all-btn")))
                    .click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.ch2-container")));
        } catch (TimeoutException e) {
            // a janela de cookies não apareceu: não há nada a fechar
        }
    }

    /**
     * Devolve o primeiro elemento visível que corresponde ao seletor CSS indicado,
     * esperando até que exista.
     *
     * @param css seletor CSS
     * @return elemento visível
     */
    public WebElement visible(String css) {
        return wait.until(d -> d.findElements(By.cssSelector(css)).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null));
    }

    /**
     * Clica num elemento esperando que esteja clicável; se outro elemento
     * (por exemplo um banner) estiver por cima, usa um clique por JavaScript.
     *
     * @param element elemento a clicar
     */
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        try {
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /** Abre a caixa de pesquisa do cabeçalho. */
    public void openSearch() {
        click(visible("[data-test='site-header-search-action']"));
    }

    /** Abre o submenu "Products" do menu principal. */
    public void openToolsMenu() {
        click(toolsMenu);
    }

    /** Abre o submenu "Products" e segue a ligação para a lista de todos os produtos. */
    public void goToAllTools() {
        openToolsMenu();
        click(visible("div[data-test='main-submenu'] a[data-test='suggestion-link']"));
    }
}

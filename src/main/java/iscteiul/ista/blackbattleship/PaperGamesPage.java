package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Classe base dos Page Objects do jogo Battleship do site papergames.io.
 * <p>
 * Reúne os elementos e as ações comuns a todas as user stories: abrir a página do jogo,
 * fechar a janela de consentimento de cookies, escolher o <i>nickname</i> e esperas
 * explícitas para lidar com o carregamento dinâmico da página (Angular).
 */
public abstract class PaperGamesPage {

    /** Endereço da página do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Tempo máximo das esperas explícitas. */
    protected static final Duration TIMEOUT = Duration.ofSeconds(20);

    /** Botões da janela de consentimento de cookies (Google Funding Choices). */
    private static final By COOKIE_DO_NOT_CONSENT = By.cssSelector("button.fc-cta-do-not-consent");
    private static final By COOKIE_CONSENT = By.cssSelector("button.fc-cta-consent");
    private static final By COOKIE_DIALOG = By.cssSelector(".fc-consent-root .fc-dialog");

    /** Janela "Who are you?" onde se escolhe o nickname. */
    protected static final By NICKNAME_DIALOG = By.cssSelector("mat-dialog-container");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[normalize-space()='Play vs robot']")
    protected WebElement playVsRobotButton;

    /** Botão "Play with a friend". */
    @FindBy(xpath = "//button[normalize-space()='Play with a friend']")
    protected WebElement playWithFriendButton;

    /** Campo de texto do nickname na janela "Who are you?". */
    @FindBy(css = "mat-dialog-container input[formcontrolname='username']")
    protected WebElement nicknameInput;

    /** Botão "Continue" da janela "Who are you?". */
    @FindBy(css = "mat-dialog-container button[type='submit']")
    protected WebElement continueButton;

    /** Título da janela "Who are you?". */
    @FindBy(css = "mat-dialog-container h2")
    protected WebElement dialogTitle;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver WebDriver usado nos testes
     */
    protected PaperGamesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    /** Abre a página do jogo Battleship e fecha a janela de cookies, se aparecer. */
    public void open() {
        driver.get(BATTLESHIP_URL);
        closeCookieConsent();
        wait.until(ExpectedConditions.visibilityOf(playVsRobotButton));
    }

    /**
     * Fecha a janela de consentimento de cookies escolhendo "Do not consent"
     * (ou "Consent", se for a única opção). Se a janela não aparecer, não faz nada.
     */
    public void closeCookieConsent() {
        try {
            WebElement button = new WebDriverWait(driver, Duration.ofSeconds(8)).until(d -> {
                List<WebElement> buttons = d.findElements(COOKIE_DO_NOT_CONSENT);
                if (buttons.isEmpty()) {
                    buttons = d.findElements(COOKIE_CONSENT);
                }
                return buttons.stream().filter(WebElement::isDisplayed).findFirst().orElse(null);
            });
            click(button);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(COOKIE_DIALOG));
        } catch (TimeoutException e) {
            // a janela de cookies não apareceu: não há nada a fechar
        }
    }

    /** Clica em "Play vs robot". */
    public void clickPlayVsRobot() {
        click(playVsRobotButton);
    }

    /** Clica em "Play with a friend". */
    public void clickPlayWithFriend() {
        click(playWithFriendButton);
    }

    /**
     * Indica se a janela "Who are you?" (escolha do nickname) está visível.
     *
     * @return true se a janela estiver visível
     */
    public boolean isNicknameDialogDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_DIALOG));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Devolve o título da janela de escolha do nickname.
     *
     * @return título da janela (por exemplo "Who are you?")
     */
    public String getNicknameDialogTitle() {
        return wait.until(ExpectedConditions.visibilityOf(dialogTitle)).getText().trim();
    }

    /**
     * Escreve o nickname na janela "Who are you?".
     *
     * @param nickname nickname a usar
     */
    public void typeNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /** Clica em "Continue" na janela "Who are you?". */
    public void clickContinue() {
        click(continueButton);
    }

    /**
     * Se a janela "Who are you?" aparecer, escreve o nickname e confirma.
     *
     * @param nickname nickname a usar
     */
    public void chooseNicknameIfAsked(String nickname) {
        if (isNicknameDialogDisplayed()) {
            typeNickname(nickname);
            clickContinue();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(NICKNAME_DIALOG));
        }
    }

    /**
     * Espera que um texto fique visível na página (por exemplo o nickname do jogador).
     *
     * @param text texto a procurar
     * @return true se o texto ficar visível dentro do tempo limite
     */
    public boolean isTextDisplayed(String text) {
        By by = By.xpath("//*[contains(normalize-space(text()), '" + text + "')]");
        try {
            wait.until(d -> d.findElements(by).stream().anyMatch(WebElement::isDisplayed));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Devolve o endereço atual do browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Espera que o browser volte à página do jogo Battleship.
     *
     * @return true se o URL passar a ser o da página do Battleship
     */
    public boolean isBackOnBattleshipPage() {
        try {
            wait.until(ExpectedConditions.urlMatches(".*/en/battleship/?$"));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Espera que o elemento esteja visível e clica nele. Se outro elemento (por exemplo
     * um anúncio) estiver por cima, faz o clique através de JavaScript.
     *
     * @param element elemento a clicar
     */
    protected void click(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Espera até existir um elemento visível com o localizador indicado.
     *
     * @param by localizador
     * @return o primeiro elemento visível
     */
    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }
}

package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object (Selenide + Page Factory) da página inicial do jogo Battleship do papergames.io.
 */
public class HomePage {

    /** Endereço da página do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[normalize-space()='Play vs robot']")
    private SelenideElement playVsRobotButton;

    /** Botão "Play with a friend". */
    @FindBy(xpath = "//button[normalize-space()='Play with a friend']")
    private SelenideElement playWithFriendButton;

    /** Botão "Do not consent" da janela de cookies. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    /** Botão "Consent" da janela de cookies. */
    @FindBy(css = "button.fc-cta-consent")
    private SelenideElement consentButton;

    /**
     * Abre a página do Battleship e fecha a janela de cookies, se aparecer.
     *
     * @return a própria página
     */
    @Step("Abrir a página do Battleship")
    public HomePage openPage() {
        open(URL);
        closeCookieConsent();
        playVsRobotButton.shouldBe(visible);
        return this;
    }

    /**
     * Fecha a janela de consentimento de cookies escolhendo "Do not consent"
     * (ou "Consent", se for a única opção). Se a janela não aparecer, não faz nada.
     */
    @Step("Fechar a janela de cookies (se aparecer)")
    public void closeCookieConsent() {
        try {
            SelenideElement button = doNotConsentButton.exists() ? doNotConsentButton : consentButton;
            button.shouldBe(visible, Duration.ofSeconds(8)).click();
        } catch (AssertionError e) {
            // a janela de cookies não apareceu: não há nada a fechar
        }
    }

    /**
     * Clica em "Play vs robot".
     *
     * @return janela de escolha do nickname
     */
    @Step("Clicar em \"Play vs robot\"")
    public NicknameDialog clickPlayVsRobot() {
        playVsRobotButton.click();
        return page(NicknameDialog.class);
    }

    /**
     * Clica em "Play with a friend".
     *
     * @return janela de escolha do nickname
     */
    @Step("Clicar em \"Play with a friend\"")
    public NicknameDialog clickPlayWithFriend() {
        playWithFriendButton.click();
        return page(NicknameDialog.class);
    }

    /**
     * Indica se a página do Battleship está aberta (o botão "Play vs robot" está visível).
     *
     * @return true se a página estiver aberta
     */
    public boolean isOpen() {
        return $("h1").shouldBe(visible).getText().contains("Battleship");
    }
}

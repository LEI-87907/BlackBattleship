package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide + Page Factory) da janela "Who are you?", onde se escolhe o nickname.
 */
public class NicknameDialog {

    /** A janela. */
    @FindBy(css = "mat-dialog-container")
    private SelenideElement dialog;

    /** Título da janela ("Who are you?"). */
    @FindBy(css = "mat-dialog-container h2")
    private SelenideElement title;

    /** Campo do nickname. */
    @FindBy(css = "mat-dialog-container input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    /** Botão "Continue". */
    @FindBy(css = "mat-dialog-container button[type='submit']")
    private SelenideElement continueButton;

    /**
     * Devolve a janela (para verificações nos testes).
     *
     * @return elemento da janela
     */
    public SelenideElement dialog() {
        return dialog;
    }

    /**
     * Devolve o título da janela.
     *
     * @return elemento do título
     */
    public SelenideElement title() {
        return title;
    }

    /**
     * Devolve o botão "Continue" (para verificações nos testes).
     *
     * @return elemento do botão
     */
    public SelenideElement continueButton() {
        return continueButton;
    }

    /**
     * Escreve o nickname sem confirmar.
     *
     * @param nickname nickname a escrever
     */
    @Step("Escrever o nickname \"{nickname}\"")
    public void typeNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Escreve o nickname e clica em "Continue".
     *
     * @param nickname nickname a usar
     */
    @Step("Escrever o nickname \"{nickname}\" e clicar em Continue")
    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.click();
    }

    /**
     * Se a janela aparecer, escreve o nickname e confirma; caso contrário não faz nada.
     *
     * @param nickname nickname a usar
     */
    @Step("Escolher o nickname \"{nickname}\" (se for pedido)")
    public void chooseNicknameIfAsked(String nickname) {
        try {
            dialog.shouldBe(visible, Duration.ofSeconds(8));
        } catch (AssertionError e) {
            return; // o nickname já estava escolhido
        }
        enterNickname(nickname);
        dialog.should(disappear);
    }
}

package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da user story US1 — escolher um nickname para jogar sem criar conta.
 * <p>
 * Cenário (Selenium IDE: {@code UserStoryTest1}): abrir a página do Battleship,
 * clicar em "Play vs robot", ver a janela "Who are you?", escrever o nickname
 * e clicar em "Continue".
 */
public class UserStory1 extends PaperGamesPage {

    /**
     * Cria o Page Object da US1.
     *
     * @param driver WebDriver usado nos testes
     */
    public UserStory1(WebDriver driver) {
        super(driver);
    }

    /**
     * Escreve o nickname e confirma com "Continue".
     *
     * @param nickname nickname a usar
     */
    public void enterNickname(String nickname) {
        typeNickname(nickname);
        clickContinue();
    }

    /**
     * Indica se a janela "Who are you?" fechou depois de confirmar o nickname.
     *
     * @return true se a janela deixou de estar visível
     */
    public boolean isNicknameDialogClosed() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(NICKNAME_DIALOG));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    /**
     * Indica se o nickname do jogador é mostrado na página.
     *
     * @param nickname nickname esperado
     * @return true se o nickname estiver visível
     */
    public boolean isNicknameShown(String nickname) {
        return isTextDisplayed(nickname);
    }
}
